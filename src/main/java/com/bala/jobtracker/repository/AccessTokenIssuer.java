package com.bala.jobtracker.repository;

import com.bala.jobtracker.model.AccessTokenGrant;
import com.bala.jobtracker.model.UserAccount;

public interface AccessTokenIssuer {
    AccessTokenGrant issue(UserAccount account);
}
