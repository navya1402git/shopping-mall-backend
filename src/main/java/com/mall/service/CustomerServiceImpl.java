package com.mall.service;

import com.mall.entity.Customer;
import com.mall.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CustomerServiceImpl implements ICustomerService {

    @Autowired
    private CustomerRepository repo;

    public Customer addCustomer(Customer customer) {
        return repo.save(customer);
    }

    public Customer updateCustomer(Long id, Customer customer) {
        Customer existing = repo.findById(id).orElseThrow();
        existing.setName(customer.getName());
        existing.setEmail(customer.getEmail());
        existing.setPhone(customer.getPhone());
        existing.setPassword(customer.getPassword());
        existing.setType(customer.getType());
        return repo.save(existing);
    }

    public Customer getCustomer(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    public void deleteCustomer(Long id) {
        repo.deleteById(id);
    }
}