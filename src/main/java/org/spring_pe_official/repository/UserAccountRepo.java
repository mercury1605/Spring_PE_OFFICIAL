package org.spring_pe_official.repository;

import org.spring_pe_official.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAccountRepo extends JpaRepository<UserAccount, Long> {


    UserAccount findByUsernameAndPassword(String username, String password);

}
