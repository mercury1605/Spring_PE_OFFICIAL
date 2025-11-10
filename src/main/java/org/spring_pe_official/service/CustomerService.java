package org.spring_pe_official.service;

import org.spring_pe_official.entity.Customer;

import java.util.List;

public interface CustomerService {


    void addCustomer(Customer customer);


    List<Customer> findAllCustomers();


}
