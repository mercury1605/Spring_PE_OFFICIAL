package org.spring_pe_official.service.impl;


import org.spring_pe_official.entity.Customer;
import org.spring_pe_official.repository.CustomerRepo;
import org.spring_pe_official.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {


    @Autowired
    private CustomerRepo repo;

    @Override
    public void addCustomer(Customer customer) {
        repo.save(customer);
    }

    @Override
    public List<Customer> findAllCustomers() {
        return repo.findAll();
    }
}
