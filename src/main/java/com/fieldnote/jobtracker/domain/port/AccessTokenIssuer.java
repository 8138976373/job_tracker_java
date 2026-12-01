package com.fieldnote.jobtracker.domain.port;

import com.fieldnote.jobtracker.domain.model.AccessTokenGrant;
import com.fieldnote.jobtracker.domain.model.UserAccount;

public interface AccessTokenIssuer {
    AccessTokenGrant issue(UserAccount account);
}
