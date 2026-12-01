package com.bala.jobtracker.service;

import com.bala.jobtracker.model.auth.AuthenticatedAccount;

public interface AuthenticationService {
    AuthenticatedAccount register(String email, String password);
    AuthenticatedAccount signIn(String email, String password);
    AuthenticatedAccount refresh(String refreshToken);
    void logout(String refreshToken);
}
