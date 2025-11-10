package org.spring_pe_official.service.impl;

import org.spring_pe_official.entity.UserAccount;
import org.spring_pe_official.repository.UserAccountRepo;
import org.spring_pe_official.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserAccountServiceImpl implements UserAccountService {
    @Autowired
    private UserAccountRepo userAccountRepo;


    @Override
    public UserAccount authenticate(String username, String password) {
        return userAccountRepo.findByUsernameAndPassword(username, password);
    }

    @Override
    public void addUserAccount(UserAccount userAccount) {
        userAccountRepo.save(userAccount);
    }
}
