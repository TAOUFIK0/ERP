package com.erp.controller;

import com.erp.service.CustomerService;
import com.erp.service.InvoiceService;
import com.erp.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reports")
@Tag(name = "Reports", description = "Rapports et tableaux de bord")
@CrossOrigin(origins = "*")
public class ReportsController {
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private CustomerService customerService;
    
    @Autowired
    private InvoiceService invoiceService;
    
    @GetMapping("/dashboard")
    @Operation(summary = "Tableau de bord principal", description = "Récupère les données du tableau de bord")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Map<String, Object>> getDashboardData() {
        Map<String, Object> dashboard = new HashMap<>();
        
        // Statistiques générales
        dashboard.put("totalProducts", productService.getActiveProductCount());
        dashboard.put("totalCustomers", customerService.getActiveCustomerCount());
        dashboard.put("totalInvoices", invoiceService.getTotalInvoiceCount());
        
        // Statistiques financières
        BigDecimal totalPaid = invoiceService.getTotalPaidAmount();
        BigDecimal totalPending = invoiceService.getTotalPendingAmount();
        dashboard.put("totalRevenue", totalPaid != null ? totalPaid : BigDecimal.ZERO);
        dashboard.put("pendingAmount", totalPending != null ? totalPending : BigDecimal.ZERO);
        
        // Inventaire
        dashboard.put("totalStock", productService.getTotalStockQuantity() != null ? productService.getTotalStockQuantity() : 0);
        dashboard.put("lowStockProducts", productService.getLowStockProducts().size());
        
        // Factures en retard
        dashboard.put("overdueInvoices", invoiceService.getOverdueInvoices().size());
        
        return ResponseEntity.ok(dashboard);
    }
    
    @GetMapping("/sales")
    @Operation(summary = "Rapport de ventes", description = "Récupère le rapport de ventes")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Map<String, Object>> getSalesReport() {
        Map<String, Object> salesReport = new HashMap<>();
        
        // Données mensuelles de ventes
        List<Object[]> monthlySales = invoiceService.getMonthlySalesData();
        salesReport.put("monthlySales", monthlySales);
        
        // Répartition par statut
        List<Object[]> statusBreakdown = invoiceService.getInvoiceCountByStatus();
        salesReport.put("statusBreakdown", statusBreakdown);
        
        // Totaux
        salesReport.put("totalPaidAmount", invoiceService.getTotalPaidAmount());
        salesReport.put("totalPendingAmount", invoiceService.getTotalPendingAmount());
        
        return ResponseEntity.ok(salesReport);
    }
    
    @GetMapping("/inventory")
    @Operation(summary = "Rapport d'inventaire", description = "Récupère le rapport d'inventaire")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Map<String, Object>> getInventoryReport() {
        Map<String, Object> inventoryReport = new HashMap<>();
        
        // Répartition par catégorie
        List<Object[]> categoryBreakdown = productService.getProductCountByCategory();
        inventoryReport.put("categoryBreakdown", categoryBreakdown);
        
        // Produits en rupture de stock
        inventoryReport.put("lowStockProducts", productService.getLowStockProducts());
        
        // Statistiques générales
        inventoryReport.put("totalProducts", productService.getActiveProductCount());
        inventoryReport.put("totalStock", productService.getTotalStockQuantity());
        
        return ResponseEntity.ok(inventoryReport);
    }
    
    @GetMapping("/customers")
    @Operation(summary = "Rapport clients", description = "Récupère le rapport des clients")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Map<String, Object>> getCustomersReport() {
        Map<String, Object> customersReport = new HashMap<>();
        
        // Répartition par pays
        List<Object[]> countryBreakdown = customerService.getCustomerCountByCountry();
        customersReport.put("countryBreakdown", countryBreakdown);
        
        // Statistiques générales
        customersReport.put("totalCustomers", customerService.getActiveCustomerCount());
        
        return ResponseEntity.ok(customersReport);
    }
    
    @GetMapping("/financial")
    @Operation(summary = "Rapport financier", description = "Récupère le rapport financier")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<Map<String, Object>> getFinancialReport() {
        Map<String, Object> financialReport = new HashMap<>();
        
        // Montants totaux
        BigDecimal totalPaid = invoiceService.getTotalPaidAmount();
        BigDecimal totalPending = invoiceService.getTotalPendingAmount();
        
        financialReport.put("totalRevenue", totalPaid != null ? totalPaid : BigDecimal.ZERO);
        financialReport.put("pendingRevenue", totalPending != null ? totalPending : BigDecimal.ZERO);
        
        // Factures en retard
        financialReport.put("overdueInvoices", invoiceService.getOverdueInvoices());
        
        // Données mensuelles
        financialReport.put("monthlySales", invoiceService.getMonthlySalesData());
        
        // Répartition par statut
        financialReport.put("statusBreakdown", invoiceService.getInvoiceCountByStatus());
        
        return ResponseEntity.ok(financialReport);
    }
    
    @GetMapping("/alerts")
    @Operation(summary = "Alertes système", description = "Récupère les alertes du système")
    public ResponseEntity<Map<String, Object>> getSystemAlerts() {
        Map<String, Object> alerts = new HashMap<>();
        
        // Produits en rupture de stock
        alerts.put("lowStockProducts", productService.getLowStockProducts());
        
        // Factures en retard
        alerts.put("overdueInvoices", invoiceService.getOverdueInvoices());
        
        // Compteurs d'alertes
        alerts.put("lowStockCount", productService.getLowStockProducts().size());
        alerts.put("overdueCount", invoiceService.getOverdueInvoices().size());
        
        return ResponseEntity.ok(alerts);
    }
}
