package com.mall.service;

import com.mall.entity.Customer;
import java.util.List;

public interface ICustomerService {
    Customer addCustomer(Customer customer);
    Customer updateCustomer(Long id, Customer customer);
    Customer getCustomer(Long id);
    List<Customer> getAllCustomers();
    void deleteCustomer(Long id);
}