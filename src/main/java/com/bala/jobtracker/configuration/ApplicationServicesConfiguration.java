package com.bala.jobtracker.configuration;

import com.bala.jobtracker.service.AuthenticationService;
import com.bala.jobtracker.service_impl.AuthenticationServiceImpl;
import com.bala.jobtracker.service.JobApplicationService;
import com.bala.jobtracker.service_impl.JobApplicationServiceImpl;
import com.bala.jobtracker.security.AccessTokenIssuer;
import com.bala.jobtracker.repository.auth.AccountStore;
import com.bala.jobtracker.repository.jobapplication.JobApplicationStore;
import com.bala.jobtracker.security.PasswordHasher;
import com.bala.jobtracker.repository.auth.RefreshTokenStore;
import java.time.Clock;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationServicesConfiguration {
    @Bean
    JobApplicationService jobApplicationService(JobApplicationStore store) {
        return new JobApplicationServiceImpl(store);
    }

    @Bean
    AuthenticationService authenticationService(AccountStore accounts, PasswordHasher passwords,
            AccessTokenIssuer tokens, RefreshTokenStore refreshTokens, Clock clock,
            @Value("${app.security.jwt.refresh-token-ttl}") Duration refreshTokenTtl) {
        return new AuthenticationServiceImpl(accounts, passwords, tokens, refreshTokens, clock,
                refreshTokenTtl);
    }
}
