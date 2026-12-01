package com.bala.jobtracker.service_impl;

import com.bala.jobtracker.service.AccountEmailTakenException;
import com.bala.jobtracker.service.AuthenticationService;
import com.bala.jobtracker.service.InvalidCredentialsException;
import com.bala.jobtracker.model.auth.AccessTokenGrant;
import com.bala.jobtracker.model.auth.AuthenticatedAccount;
import com.bala.jobtracker.model.auth.RefreshTokenGrant;
import com.bala.jobtracker.model.auth.UserAccount;
import com.bala.jobtracker.security.AccessTokenIssuer;
import com.bala.jobtracker.repository.auth.AccountStore;
import com.bala.jobtracker.security.PasswordHasher;
import com.bala.jobtracker.repository.auth.RefreshTokenStore;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Locale;
import java.nio.charset.StandardCharsets;

public class AuthenticationServiceImpl implements AuthenticationService {
    private final AccountStore accountStore;
    private final PasswordHasher passwordHasher;
    private final AccessTokenIssuer tokenIssuer;
    private final RefreshTokenStore refreshTokens;
    private final Clock clock;
    private final Duration refreshTokenTtl;

    public AuthenticationServiceImpl(AccountStore accountStore, PasswordHasher passwordHasher,
            AccessTokenIssuer tokenIssuer, RefreshTokenStore refreshTokens, Clock clock,
            Duration refreshTokenTtl) {
        this.accountStore = accountStore;
        this.passwordHasher = passwordHasher;
        this.tokenIssuer = tokenIssuer;
        this.refreshTokens = refreshTokens;
        this.clock = clock;
        if (refreshTokenTtl.isNegative() || refreshTokenTtl.isZero()) {
            throw new IllegalArgumentException("Refresh-token lifetime must be positive.");
        }
        this.refreshTokenTtl = refreshTokenTtl;
    }

    public AuthenticatedAccount register(String email, String password) {
        validatePasswordLength(password);
        var normalizedEmail = normalizeEmail(email);
        if (accountStore.findByEmail(normalizedEmail).isPresent()) {
            throw new AccountEmailTakenException();
        }
        return authenticate(accountStore.create(normalizedEmail, passwordHasher.hash(password)));
    }

    public AuthenticatedAccount signIn(String email, String password) {
        validatePasswordLength(password);
        var account = accountStore.findByEmail(normalizeEmail(email))
                .filter(candidate -> passwordHasher.matches(password, candidate.passwordHash()))
                .orElseThrow(InvalidCredentialsException::new);
        return authenticate(account);
    }

    public AuthenticatedAccount refresh(String refreshToken) {
        Instant now = clock.instant();
        var rotation = refreshTokens.rotate(refreshToken, now, now.plus(refreshTokenTtl))
                .orElseThrow(InvalidCredentialsException::new);
        return authenticate(rotation.account(), rotation.refreshToken());
    }

    public void logout(String refreshToken) {
        refreshTokens.revoke(refreshToken, clock.instant());
    }

    private AuthenticatedAccount authenticate(UserAccount account) {
        Instant now = clock.instant();
        return authenticate(account, refreshTokens.issue(account.id(), now.plus(refreshTokenTtl)));
    }

    private AuthenticatedAccount authenticate(UserAccount account, RefreshTokenGrant refreshToken) {
        AccessTokenGrant grant = tokenIssuer.issue(account);
        return new AuthenticatedAccount(account.id(), account.email(), grant.accessToken(),
                grant.expiresAt(), refreshToken.token(), refreshToken.expiresAt());
    }

    private static void validatePasswordLength(String password) {
        if (password.codePointCount(0, password.length()) < 6) {
            throw new IllegalArgumentException("Password must contain at least 6 characters.");
        }
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Password must not exceed 72 UTF-8 bytes.");
        }
    }

    private static String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
