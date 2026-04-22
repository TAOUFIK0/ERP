package com.erp.service;

import com.erp.entity.Product;
import com.erp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<Product> getAllProducts() {
        return productRepository.findByActiveTrue();
    }
    
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findByActiveTrue(pageable);
    }
    
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    public Optional<Product> getProductBySku(String sku) {
        return productRepository.findBySku(sku);
    }
    
    public Product saveProduct(Product product) {
        // Vérifier l'unicité du SKU
        if (product.getId() == null) {
            Optional<Product> existingProduct = productRepository.findBySku(product.getSku());
            if (existingProduct.isPresent()) {
                throw new RuntimeException("Un produit avec ce SKU existe déjà");
            }
        }
        return productRepository.save(product);
    }
    
    public Product updateProduct(Long id, Product productDetails) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setName(productDetails.getName());
                    product.setDescription(productDetails.getDescription());
                    product.setPrice(productDetails.getPrice());
                    product.setStockQuantity(productDetails.getStockQuantity());
                    product.setMinStockThreshold(productDetails.getMinStockThreshold());
                    product.setCategory(productDetails.getCategory());
                    product.setSupplier(productDetails.getSupplier());
                    product.setActive(productDetails.getActive());
                    return productRepository.save(product);
                })
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID: " + id));
    }
    
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID: " + id));
        
        // Soft delete - marquer comme inactif au lieu de supprimer
        product.setActive(false);
        productRepository.save(product);
    }
    
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
    
    public List<Product> getProductsBySupplier(String supplier) {
        return productRepository.findBySupplier(supplier);
    }
    
    public List<Product> getLowStockProducts() {
        return productRepository.findLowStockProducts();
    }
    
    public Page<Product> searchProducts(String keyword, Pageable pageable) {
        return productRepository.searchProducts(keyword, pageable);
    }
    
    public Product updateStock(Long productId, Integer newQuantity) {
        return productRepository.findById(productId)
                .map(product -> {
                    product.setStockQuantity(newQuantity);
                    return productRepository.save(product);
                })
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID: " + productId));
    }
    
    public Product adjustStock(Long productId, Integer adjustment) {
        return productRepository.findById(productId)
                .map(product -> {
                    int newQuantity = product.getStockQuantity() + adjustment;
                    if (newQuantity < 0) {
                        throw new RuntimeException("Stock insuffisant pour le produit: " + product.getName());
                    }
                    product.setStockQuantity(newQuantity);
                    return productRepository.save(product);
                })
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID: " + productId));
    }
    
    public long getActiveProductCount() {
        return productRepository.countActiveProducts();
    }
    
    public Integer getTotalStockQuantity() {
        return productRepository.getTotalStockQuantity();
    }
    
    public List<Object[]> getProductCountByCategory() {
        return productRepository.getProductCountByCategory();
    }
}
