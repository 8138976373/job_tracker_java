package com.bala.jobtracker.security;

import com.bala.jobtracker.model.auth.AccessTokenGrant;
import com.bala.jobtracker.model.auth.UserAccount;

public interface AccessTokenIssuer {
    AccessTokenGrant issue(UserAccount account);
}
