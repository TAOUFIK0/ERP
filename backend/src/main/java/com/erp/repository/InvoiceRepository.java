package com.erp.repository;

import com.erp.entity.Invoice;
import com.erp.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    
    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);
    
    List<Invoice> findByCustomer(Customer customer);
    
    Page<Invoice> findByCustomer(Customer customer, Pageable pageable);
    
    @Query("SELECT i FROM Invoice i WHERE i.invoiceDate BETWEEN :startDate AND :endDate")
    List<Invoice> findByDateRange(@Param("startDate") LocalDateTime startDate, 
                                 @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT i FROM Invoice i WHERE i.invoiceDate BETWEEN :startDate AND :endDate")
    Page<Invoice> findByDateRange(@Param("startDate") LocalDateTime startDate, 
                                 @Param("endDate") LocalDateTime endDate, 
                                 Pageable pageable);
    
    @Query("SELECT i FROM Invoice i WHERE " +
           "(LOWER(i.invoiceNumber) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(i.customer.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(i.customer.company) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Invoice> searchInvoices(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT COUNT(i) FROM Invoice i")
    long countTotalInvoices();
    
    @Query("SELECT SUM(i.totalAmount) FROM Invoice i WHERE i.status = 'PAID'")
    BigDecimal getTotalPaidAmount();
    
    @Query("SELECT SUM(i.totalAmount) FROM Invoice i WHERE i.status = 'SENT' OR i.status = 'OVERDUE'")
    BigDecimal getTotalPendingAmount();
    
    @Query("SELECT i.status, COUNT(i) FROM Invoice i GROUP BY i.status")
    List<Object[]> getInvoiceCountByStatus();
    
    @Query("SELECT YEAR(i.invoiceDate), MONTH(i.invoiceDate), SUM(i.totalAmount) " +
           "FROM Invoice i WHERE i.status = 'PAID' " +
           "GROUP BY YEAR(i.invoiceDate), MONTH(i.invoiceDate) " +
           "ORDER BY YEAR(i.invoiceDate), MONTH(i.invoiceDate)")
    List<Object[]> getMonthlySalesData();
    
    @Query("SELECT i FROM Invoice i WHERE i.dueDate < :currentDate AND i.status = 'SENT'")
    List<Invoice> findOverdueInvoices(@Param("currentDate") LocalDateTime currentDate);
}
