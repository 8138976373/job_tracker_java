package com.fieldnote.jobtracker.infrastructure.security;

import com.fieldnote.jobtracker.domain.model.AccessTokenGrant;
import com.fieldnote.jobtracker.domain.model.UserAccount;
import com.fieldnote.jobtracker.domain.port.AccessTokenIssuer;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

@Component
public class JwtAccessTokenIssuer implements AccessTokenIssuer {
    private final JwtEncoder encoder;
    private final Clock clock;
    private final String issuer;
    private final Duration ttl;

    public JwtAccessTokenIssuer(JwtEncoder encoder, Clock clock,
            @Value("${app.security.jwt.issuer}") String issuer,
            @Value("${app.security.jwt.access-token-ttl}") Duration ttl) {
        this.encoder = encoder;
        this.clock = clock;
        this.issuer = issuer;
        if (ttl.isNegative() || ttl.isZero()) throw new IllegalArgumentException("JWT access-token lifetime must be positive.");
        this.ttl = ttl;
    }

    @Override
    public AccessTokenGrant issue(UserAccount account) {
        Instant now = clock.instant();
        Instant expiresAt = now.plus(ttl);
        var claims = JwtClaimsSet.builder().issuer(issuer).issuedAt(now).expiresAt(expiresAt)
                .subject(account.id().toString()).claim("email", account.email()).build();
        var header = JwsHeader.with(MacAlgorithm.HS256).type("JWT").build();
        return new AccessTokenGrant(encoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue(), expiresAt);
    }
}
