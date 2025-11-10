package org.spring_pe_official.config;

import org.spring_pe_official.entity.Customer;
import org.spring_pe_official.entity.UserAccount;
import org.spring_pe_official.service.CustomerService;
import org.spring_pe_official.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class DataInitializer implements CommandLineRunner {


    //auto wire cac service tai day de insert vao database

    @Autowired
    private UserAccountService userAccountService;

    @Autowired
    private CustomerService customerService;

    @Override
    public void run(String... args) throws Exception {

        UserAccount u1 = new UserAccount("manager", "123", 1);
        UserAccount u2 = new UserAccount("staff", "123", 2);
        UserAccount u3 = new UserAccount("guest", "123", 3);
        userAccountService.addUserAccount(u1);
        userAccountService.addUserAccount(u2);
        userAccountService.addUserAccount(u3);

        Customer c1 = new Customer("Anh huy", "123123123", "Le Van Hien");
        Customer c2 = new Customer("Anh Tai", "01232122", "Le Van Hien");
        Customer c3 = new Customer("Anh Minh", "000011111", "Le Van Hien");
        customerService.addCustomer(c1);
        customerService.addCustomer(c2);
        customerService.addCustomer(c3);


    }
}
