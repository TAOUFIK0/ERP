package com.erp.repository;

import com.erp.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    Optional<Customer> findByEmail(String email);
    
    List<Customer> findByActiveTrue();
    
    Page<Customer> findByActiveTrue(Pageable pageable);
    
    List<Customer> findByCompany(String company);
    
    @Query("SELECT c FROM Customer c WHERE " +
           "(LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(c.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(c.company) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND c.active = true")
    Page<Customer> searchCustomers(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT COUNT(c) FROM Customer c WHERE c.active = true")
    long countActiveCustomers();
    
    @Query("SELECT c.country, COUNT(c) FROM Customer c WHERE c.active = true GROUP BY c.country")
    List<Object[]> getCustomerCountByCountry();
}
