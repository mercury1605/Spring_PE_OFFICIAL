package org.spring_pe_official.service;

import org.spring_pe_official.entity.UserAccount;

public interface UserAccountService {


    UserAccount authenticate(String username, String password);

    void addUserAccount(UserAccount userAccount);



}
