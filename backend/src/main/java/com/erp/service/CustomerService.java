package com.erp.service;

import com.erp.entity.Customer;
import com.erp.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CustomerService {
    
    @Autowired
    private CustomerRepository customerRepository;
    
    public List<Customer> getAllCustomers() {
        return customerRepository.findByActiveTrue();
    }
    
    public Page<Customer> getAllCustomers(Pageable pageable) {
        return customerRepository.findByActiveTrue(pageable);
    }
    
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }
    
    public Optional<Customer> getCustomerByEmail(String email) {
        return customerRepository.findByEmail(email);
    }
    
    public Customer saveCustomer(Customer customer) {
        // Vérifier l'unicité de l'email
        if (customer.getId() == null && customer.getEmail() != null) {
            Optional<Customer> existingCustomer = customerRepository.findByEmail(customer.getEmail());
            if (existingCustomer.isPresent()) {
                throw new RuntimeException("Un client avec cet email existe déjà");
            }
        }
        return customerRepository.save(customer);
    }
    
    public Customer updateCustomer(Long id, Customer customerDetails) {
        return customerRepository.findById(id)
                .map(customer -> {
                    customer.setName(customerDetails.getName());
                    customer.setEmail(customerDetails.getEmail());
                    customer.setPhone(customerDetails.getPhone());
                    customer.setAddress(customerDetails.getAddress());
                    customer.setCity(customerDetails.getCity());
                    customer.setPostalCode(customerDetails.getPostalCode());
                    customer.setCountry(customerDetails.getCountry());
                    customer.setCompany(customerDetails.getCompany());
                    customer.setTaxNumber(customerDetails.getTaxNumber());
                    customer.setActive(customerDetails.getActive());
                    return customerRepository.save(customer);
                })
                .orElseThrow(() -> new RuntimeException("Client non trouvé avec l'ID: " + id));
    }
    
    public void deleteCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé avec l'ID: " + id));
        
        // Soft delete - marquer comme inactif au lieu de supprimer
        customer.setActive(false);
        customerRepository.save(customer);
    }
    
    public List<Customer> getCustomersByCompany(String company) {
        return customerRepository.findByCompany(company);
    }
    
    public Page<Customer> searchCustomers(String keyword, Pageable pageable) {
        return customerRepository.searchCustomers(keyword, pageable);
    }
    
    public long getActiveCustomerCount() {
        return customerRepository.countActiveCustomers();
    }
    
    public List<Object[]> getCustomerCountByCountry() {
        return customerRepository.getCustomerCountByCountry();
    }
}
