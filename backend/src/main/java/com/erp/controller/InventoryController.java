package com.erp.controller;

import com.erp.dto.ProductDto;
import com.erp.entity.Product;
import com.erp.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/inventory")
@Tag(name = "Inventory", description = "Gestion de l'inventaire")
@CrossOrigin(origins = "*")
public class InventoryController {
    
    @Autowired
    private ProductService productService;
    
    @GetMapping("/products")
    @Operation(summary = "Obtenir tous les produits", description = "Récupère la liste de tous les produits actifs")
    public ResponseEntity<Page<ProductDto>> getAllProducts(
            @Parameter(description = "Numéro de page (0-based)")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Taille de page")
            @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Champ de tri")
            @RequestParam(defaultValue = "name") String sortBy,
            @Parameter(description = "Direction du tri")
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : 
                Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> products = productService.getAllProducts(pageable);
        
        Page<ProductDto> productDtos = products.map(this::convertToDto);
        
        return ResponseEntity.ok(productDtos);
    }
    
    @GetMapping("/products/{id}")
    @Operation(summary = "Obtenir un produit par ID", description = "Récupère un produit spécifique par son ID")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(convertToDto(product)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/products")
    @Operation(summary = "Créer un nouveau produit", description = "Ajoute un nouveau produit à l'inventaire")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductDto> createProduct(@Valid @RequestBody ProductDto productDto) {
        try {
            Product product = convertToEntity(productDto);
            Product savedProduct = productService.saveProduct(product);
            return new ResponseEntity<>(convertToDto(savedProduct), HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/products/{id}")
    @Operation(summary = "Mettre à jour un produit", description = "Met à jour un produit existant")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductDto productDto) {
        try {
            Product productDetails = convertToEntity(productDto);
            Product updatedProduct = productService.updateProduct(id, productDetails);
            return ResponseEntity.ok(convertToDto(updatedProduct));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/products/{id}")
    @Operation(summary = "Supprimer un produit", description = "Supprime un produit de l'inventaire (soft delete)")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/products/search")
    @Operation(summary = "Rechercher des produits", description = "Recherche des produits par mot-clé")
    public ResponseEntity<Page<ProductDto>> searchProducts(
            @Parameter(description = "Mot-clé de recherche")
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productService.searchProducts(keyword, pageable);
        Page<ProductDto> productDtos = products.map(this::convertToDto);
        
        return ResponseEntity.ok(productDtos);
    }
    
    @GetMapping("/products/low-stock")
    @Operation(summary = "Produits en rupture de stock", description = "Récupère les produits avec un stock faible")
    public ResponseEntity<List<ProductDto>> getLowStockProducts() {
        List<Product> products = productService.getLowStockProducts();
        List<ProductDto> productDtos = products.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(productDtos);
    }
    
    @PutMapping("/products/{id}/stock")
    @Operation(summary = "Mettre à jour le stock", description = "Met à jour la quantité en stock d'un produit")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductDto> updateStock(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> request) {
        
        try {
            Integer newQuantity = request.get("quantity");
            if (newQuantity == null || newQuantity < 0) {
                return ResponseEntity.badRequest().build();
            }
            
            Product updatedProduct = productService.updateStock(id, newQuantity);
            return ResponseEntity.ok(convertToDto(updatedProduct));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/products/{id}/adjust-stock")
    @Operation(summary = "Ajuster le stock", description = "Ajuste la quantité en stock (peut être positif ou négatif)")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    public ResponseEntity<ProductDto> adjustStock(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> request) {
        
        try {
            Integer adjustment = request.get("adjustment");
            if (adjustment == null) {
                return ResponseEntity.badRequest().build();
            }
            
            Product updatedProduct = productService.adjustStock(id, adjustment);
            return ResponseEntity.ok(convertToDto(updatedProduct));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/products/stats")
    @Operation(summary = "Statistiques d'inventaire", description = "Récupère les statistiques de l'inventaire")
    public ResponseEntity<Map<String, Object>> getInventoryStats() {
        Map<String, Object> stats = Map.of(
                "totalProducts", productService.getActiveProductCount(),
                "totalStock", productService.getTotalStockQuantity() != null ? productService.getTotalStockQuantity() : 0,
                "lowStockCount", productService.getLowStockProducts().size(),
                "categoryBreakdown", productService.getProductCountByCategory()
        );
        
        return ResponseEntity.ok(stats);
    }
    
    // Méthodes de conversion
    private ProductDto convertToDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setSku(product.getSku());
        dto.setPrice(product.getPrice());
        dto.setStockQuantity(product.getStockQuantity());
        dto.setMinStockThreshold(product.getMinStockThreshold());
        dto.setCategory(product.getCategory());
        dto.setSupplier(product.getSupplier());
        dto.setActive(product.getActive());
        return dto;
    }
    
    private Product convertToEntity(ProductDto dto) {
        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setSku(dto.getSku());
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());
        product.setMinStockThreshold(dto.getMinStockThreshold());
        product.setCategory(dto.getCategory());
        product.setSupplier(dto.getSupplier());
        product.setActive(dto.getActive() != null ? dto.getActive() : true);
        return product;
    }
}
