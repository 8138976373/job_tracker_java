package com.fieldnote.jobtracker.configuration;

import com.fieldnote.jobtracker.application.AuthenticationService;
import com.fieldnote.jobtracker.application.JobApplicationService;
import com.fieldnote.jobtracker.domain.port.AccessTokenIssuer;
import com.fieldnote.jobtracker.domain.port.AccountStore;
import com.fieldnote.jobtracker.domain.port.JobApplicationStore;
import com.fieldnote.jobtracker.domain.port.PasswordHasher;
import com.fieldnote.jobtracker.domain.port.RefreshTokenStore;
import java.time.Clock;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationServicesConfiguration {
    @Bean
    JobApplicationService jobApplicationService(JobApplicationStore store) {
        return new JobApplicationService(store);
    }

    @Bean
    AuthenticationService authenticationService(AccountStore accounts, PasswordHasher passwords,
            AccessTokenIssuer tokens, RefreshTokenStore refreshTokens, Clock clock,
            @Value("${app.security.jwt.refresh-token-ttl}") Duration refreshTokenTtl) {
        return new AuthenticationService(accounts, passwords, tokens, refreshTokens, clock,
                refreshTokenTtl);
    }
}
