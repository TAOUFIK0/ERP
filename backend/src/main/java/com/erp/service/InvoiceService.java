package com.erp.service;

import com.erp.entity.Invoice;
import com.erp.entity.InvoiceItem;
import com.erp.entity.InvoiceStatus;
import com.erp.entity.Customer;
import com.erp.entity.Product;
import com.erp.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InvoiceService {
    
    @Autowired
    private InvoiceRepository invoiceRepository;
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private CustomerService customerService;
    
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }
    
    public Page<Invoice> getAllInvoices(Pageable pageable) {
        return invoiceRepository.findAll(pageable);
    }
    
    public Optional<Invoice> getInvoiceById(Long id) {
        return invoiceRepository.findById(id);
    }
    
    public Optional<Invoice> getInvoiceByNumber(String invoiceNumber) {
        return invoiceRepository.findByInvoiceNumber(invoiceNumber);
    }
    
    public Invoice saveInvoice(Invoice invoice) {
        // Calculer les totaux
        invoice.calculateTotals();
        return invoiceRepository.save(invoice);
    }
    
    public Invoice createInvoice(Long customerId) {
        Customer customer = customerService.getCustomerById(customerId)
                .orElseThrow(() -> new RuntimeException("Client non trouvé avec l'ID: " + customerId));
        
        Invoice invoice = new Invoice(customer);
        invoice.setDueDate(LocalDateTime.now().plusDays(30)); // Échéance à 30 jours
        return invoiceRepository.save(invoice);
    }
    
    public Invoice addItemToInvoice(Long invoiceId, Long productId, Integer quantity, BigDecimal unitPrice) {
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Facture non trouvée avec l'ID: " + invoiceId));
        
        Product product = productService.getProductById(productId)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID: " + productId));
        
        // Vérifier le stock
        if (product.getStockQuantity() < quantity) {
            throw new RuntimeException("Stock insuffisant pour le produit: " + product.getName());
        }
        
        InvoiceItem item = new InvoiceItem(product, quantity, unitPrice != null ? unitPrice : product.getPrice());
        invoice.addItem(item);
        
        // Décrémenter le stock
        productService.adjustStock(productId, -quantity);
        
        return invoiceRepository.save(invoice);
    }
    
    public Invoice updateInvoice(Long id, Invoice invoiceDetails) {
        return invoiceRepository.findById(id)
                .map(invoice -> {
                    invoice.setDueDate(invoiceDetails.getDueDate());
                    invoice.setStatus(invoiceDetails.getStatus());
                    invoice.setNotes(invoiceDetails.getNotes());
                    invoice.calculateTotals();
                    return invoiceRepository.save(invoice);
                })
                .orElseThrow(() -> new RuntimeException("Facture non trouvée avec l'ID: " + id));
    }
    
    public void deleteInvoice(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facture non trouvée avec l'ID: " + id));
        
        // Remettre les produits en stock si la facture n'est pas payée
        if (!invoice.getStatus().equals(InvoiceStatus.PAID)) {
            for (InvoiceItem item : invoice.getItems()) {
                productService.adjustStock(item.getProduct().getId(), item.getQuantity());
            }
        }
        
        invoiceRepository.delete(invoice);
    }
    
    public List<Invoice> getInvoicesByCustomer(Customer customer) {
        return invoiceRepository.findByCustomer(customer);
    }
    
    public Page<Invoice> getInvoicesByCustomer(Customer customer, Pageable pageable) {
        return invoiceRepository.findByCustomer(customer, pageable);
    }
    
    public List<Invoice> getInvoicesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return invoiceRepository.findByDateRange(startDate, endDate);
    }
    
    public Page<Invoice> searchInvoices(String keyword, Pageable pageable) {
        return invoiceRepository.searchInvoices(keyword, pageable);
    }
    
    public Invoice markAsPaid(Long invoiceId) {
        return invoiceRepository.findById(invoiceId)
                .map(invoice -> {
                    invoice.setStatus(InvoiceStatus.PAID);
                    return invoiceRepository.save(invoice);
                })
                .orElseThrow(() -> new RuntimeException("Facture non trouvée avec l'ID: " + invoiceId));
    }
    
    public Invoice markAsSent(Long invoiceId) {
        return invoiceRepository.findById(invoiceId)
                .map(invoice -> {
                    invoice.setStatus(InvoiceStatus.SENT);
                    return invoiceRepository.save(invoice);
                })
                .orElseThrow(() -> new RuntimeException("Facture non trouvée avec l'ID: " + invoiceId));
    }
    
    public List<Invoice> getOverdueInvoices() {
        return invoiceRepository.findOverdueInvoices(LocalDateTime.now());
    }
    
    public void updateOverdueInvoices() {
        List<Invoice> overdueInvoices = getOverdueInvoices();
        for (Invoice invoice : overdueInvoices) {
            invoice.setStatus(InvoiceStatus.OVERDUE);
            invoiceRepository.save(invoice);
        }
    }
    
    public long getTotalInvoiceCount() {
        return invoiceRepository.countTotalInvoices();
    }
    
    public BigDecimal getTotalPaidAmount() {
        return invoiceRepository.getTotalPaidAmount();
    }
    
    public BigDecimal getTotalPendingAmount() {
        return invoiceRepository.getTotalPendingAmount();
    }
    
    public List<Object[]> getInvoiceCountByStatus() {
        return invoiceRepository.getInvoiceCountByStatus();
    }
    
    public List<Object[]> getMonthlySalesData() {
        return invoiceRepository.getMonthlySalesData();
    }
}
