package com.erp.controller;

import com.erp.dto.CustomerDto;
import com.erp.entity.Customer;
import com.erp.entity.Invoice;
import com.erp.service.CustomerService;
import com.erp.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/billing")
@Tag(name = "Billing", description = "Gestion de la facturation")
@CrossOrigin(origins = "*")
public class BillingController {
    
    @Autowired
    private InvoiceService invoiceService;
    
    @Autowired
    private CustomerService customerService;
    
    // === GESTION DES CLIENTS ===
    
    @GetMapping("/customers")
    @Operation(summary = "Obtenir tous les clients", description = "Récupère la liste de tous les clients actifs")
    public ResponseEntity<Page<CustomerDto>> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : 
                Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Customer> customers = customerService.getAllCustomers(pageable);
        
        Page<CustomerDto> customerDtos = customers.map(this::convertCustomerToDto);
        
        return ResponseEntity.ok(customerDtos);
    }
    
    @GetMapping("/customers/{id}")
    @Operation(summary = "Obtenir un client par ID", description = "Récupère un client spécifique par son ID")
    public ResponseEntity<CustomerDto> getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id)
                .map(customer -> ResponseEntity.ok(convertCustomerToDto(customer)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/customers")
    @Operation(summary = "Créer un nouveau client", description = "Ajoute un nouveau client")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<CustomerDto> createCustomer(@Valid @RequestBody CustomerDto customerDto) {
        try {
            Customer customer = convertCustomerToEntity(customerDto);
            Customer savedCustomer = customerService.saveCustomer(customer);
            return new ResponseEntity<>(convertCustomerToDto(savedCustomer), HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/customers/{id}")
    @Operation(summary = "Mettre à jour un client", description = "Met à jour un client existant")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<CustomerDto> updateCustomer(@PathVariable Long id, @Valid @RequestBody CustomerDto customerDto) {
        try {
            Customer customerDetails = convertCustomerToEntity(customerDto);
            Customer updatedCustomer = customerService.updateCustomer(id, customerDetails);
            return ResponseEntity.ok(convertCustomerToDto(updatedCustomer));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/customers/{id}")
    @Operation(summary = "Supprimer un client", description = "Supprime un client (soft delete)")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        try {
            customerService.deleteCustomer(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/customers/search")
    @Operation(summary = "Rechercher des clients", description = "Recherche des clients par mot-clé")
    public ResponseEntity<Page<CustomerDto>> searchCustomers(
            @Parameter(description = "Mot-clé de recherche")
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Customer> customers = customerService.searchCustomers(keyword, pageable);
        Page<CustomerDto> customerDtos = customers.map(this::convertCustomerToDto);
        
        return ResponseEntity.ok(customerDtos);
    }
    
    // === GESTION DES FACTURES ===
    
    @GetMapping("/invoices")
    @Operation(summary = "Obtenir toutes les factures", description = "Récupère la liste de toutes les factures")
    public ResponseEntity<Page<Invoice>> getAllInvoices(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "invoiceDate") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : 
                Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Invoice> invoices = invoiceService.getAllInvoices(pageable);
        
        return ResponseEntity.ok(invoices);
    }
    
    @GetMapping("/invoices/{id}")
    @Operation(summary = "Obtenir une facture par ID", description = "Récupère une facture spécifique par son ID")
    public ResponseEntity<Invoice> getInvoiceById(@PathVariable Long id) {
        return invoiceService.getInvoiceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/invoices")
    @Operation(summary = "Créer une nouvelle facture", description = "Crée une nouvelle facture pour un client")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Invoice> createInvoice(@RequestBody Map<String, Long> request) {
        try {
            Long customerId = request.get("customerId");
            if (customerId == null) {
                return ResponseEntity.badRequest().build();
            }
            
            Invoice invoice = invoiceService.createInvoice(customerId);
            return new ResponseEntity<>(invoice, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/invoices/{id}/items")
    @Operation(summary = "Ajouter un article à une facture", description = "Ajoute un article à une facture existante")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Invoice> addItemToInvoice(
            @PathVariable Long id,
            @RequestBody Map<String, Object> request) {
        
        try {
            Long productId = Long.valueOf(request.get("productId").toString());
            Integer quantity = Integer.valueOf(request.get("quantity").toString());
            BigDecimal unitPrice = request.get("unitPrice") != null ? 
                    new BigDecimal(request.get("unitPrice").toString()) : null;
            
            Invoice updatedInvoice = invoiceService.addItemToInvoice(id, productId, quantity, unitPrice);
            return ResponseEntity.ok(updatedInvoice);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/invoices/{id}")
    @Operation(summary = "Mettre à jour une facture", description = "Met à jour une facture existante")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Invoice> updateInvoice(@PathVariable Long id, @RequestBody Invoice invoiceDetails) {
        try {
            Invoice updatedInvoice = invoiceService.updateInvoice(id, invoiceDetails);
            return ResponseEntity.ok(updatedInvoice);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/invoices/{id}")
    @Operation(summary = "Supprimer une facture", description = "Supprime une facture")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteInvoice(@PathVariable Long id) {
        try {
            invoiceService.deleteInvoice(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/invoices/{id}/mark-paid")
    @Operation(summary = "Marquer comme payée", description = "Marque une facture comme payée")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Invoice> markInvoiceAsPaid(@PathVariable Long id) {
        try {
            Invoice updatedInvoice = invoiceService.markAsPaid(id);
            return ResponseEntity.ok(updatedInvoice);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/invoices/{id}/mark-sent")
    @Operation(summary = "Marquer comme envoyée", description = "Marque une facture comme envoyée")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Invoice> markInvoiceAsSent(@PathVariable Long id) {
        try {
            Invoice updatedInvoice = invoiceService.markAsSent(id);
            return ResponseEntity.ok(updatedInvoice);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/invoices/search")
    @Operation(summary = "Rechercher des factures", description = "Recherche des factures par mot-clé")
    public ResponseEntity<Page<Invoice>> searchInvoices(
            @Parameter(description = "Mot-clé de recherche")
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Invoice> invoices = invoiceService.searchInvoices(keyword, pageable);
        
        return ResponseEntity.ok(invoices);
    }
    
    @GetMapping("/invoices/date-range")
    @Operation(summary = "Factures par période", description = "Récupère les factures dans une période donnée")
    public ResponseEntity<List<Invoice>> getInvoicesByDateRange(
            @Parameter(description = "Date de début")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @Parameter(description = "Date de fin")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        
        List<Invoice> invoices = invoiceService.getInvoicesByDateRange(startDate, endDate);
        return ResponseEntity.ok(invoices);
    }
    
    @GetMapping("/invoices/overdue")
    @Operation(summary = "Factures en retard", description = "Récupère les factures en retard de paiement")
    public ResponseEntity<List<Invoice>> getOverdueInvoices() {
        List<Invoice> overdueInvoices = invoiceService.getOverdueInvoices();
        return ResponseEntity.ok(overdueInvoices);
    }
    
    @GetMapping("/invoices/stats")
    @Operation(summary = "Statistiques de facturation", description = "Récupère les statistiques de facturation")
    public ResponseEntity<Map<String, Object>> getBillingStats() {
        Map<String, Object> stats = Map.of(
                "totalInvoices", invoiceService.getTotalInvoiceCount(),
                "totalPaidAmount", invoiceService.getTotalPaidAmount() != null ? invoiceService.getTotalPaidAmount() : BigDecimal.ZERO,
                "totalPendingAmount", invoiceService.getTotalPendingAmount() != null ? invoiceService.getTotalPendingAmount() : BigDecimal.ZERO,
                "statusBreakdown", invoiceService.getInvoiceCountByStatus(),
                "overdueCount", invoiceService.getOverdueInvoices().size()
        );
        
        return ResponseEntity.ok(stats);
    }
    
    // Méthodes de conversion pour Customer
    private CustomerDto convertCustomerToDto(Customer customer) {
        CustomerDto dto = new CustomerDto();
        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setAddress(customer.getAddress());
        dto.setCity(customer.getCity());
        dto.setPostalCode(customer.getPostalCode());
        dto.setCountry(customer.getCountry());
        dto.setCompany(customer.getCompany());
        dto.setTaxNumber(customer.getTaxNumber());
        dto.setActive(customer.getActive());
        return dto;
    }
    
    private Customer convertCustomerToEntity(CustomerDto dto) {
        Customer customer = new Customer();
        customer.setId(dto.getId());
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPhone(dto.getPhone());
        customer.setAddress(dto.getAddress());
        customer.setCity(dto.getCity());
        customer.setPostalCode(dto.getPostalCode());
        customer.setCountry(dto.getCountry());
        customer.setCompany(dto.getCompany());
        customer.setTaxNumber(dto.getTaxNumber());
        customer.setActive(dto.getActive() != null ? dto.getActive() : true);
        return customer;
    }
}
