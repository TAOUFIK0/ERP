package com.erp.service;

import com.erp.entity.Product;
import com.erp.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    
    @Mock
    private ProductRepository productRepository;
    
    @InjectMocks
    private ProductService productService;
    
    private Product product;
    
    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        product.setSku("TEST001");
        product.setPrice(new BigDecimal("99.99"));
        product.setStockQuantity(10);
        product.setMinStockThreshold(5);
        product.setActive(true);
    }
    
    @Test
    void testGetAllProducts() {
        // Given
        List<Product> products = Arrays.asList(product);
        when(productRepository.findByActiveTrue()).thenReturn(products);
        
        // When
        List<Product> result = productService.getAllProducts();
        
        // Then
        assertEquals(1, result.size());
        assertEquals("Test Product", result.get(0).getName());
        verify(productRepository).findByActiveTrue();
    }
    
    @Test
    void testGetProductById() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        
        // When
        Optional<Product> result = productService.getProductById(1L);
        
        // Then
        assertTrue(result.isPresent());
        assertEquals("Test Product", result.get().getName());
        verify(productRepository).findById(1L);
    }
    
    @Test
    void testSaveProduct() {
        // Given
        when(productRepository.findBySku("TEST001")).thenReturn(Optional.empty());
        when(productRepository.save(any(Product.class))).thenReturn(product);
        
        // When
        Product result = productService.saveProduct(product);
        
        // Then
        assertEquals("Test Product", result.getName());
        verify(productRepository).findBySku("TEST001");
        verify(productRepository).save(product);
    }
    
    @Test
    void testSaveProductWithExistingSku() {
        // Given
        Product newProduct = new Product();
        newProduct.setName("New Product");
        newProduct.setSku("TEST001");
        
        when(productRepository.findBySku("TEST001")).thenReturn(Optional.of(product));
        
        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            productService.saveProduct(newProduct);
        });
        
        assertEquals("Un produit avec ce SKU existe déjà", exception.getMessage());
        verify(productRepository).findBySku("TEST001");
        verify(productRepository, never()).save(any(Product.class));
    }
    
    @Test
    void testUpdateStock() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(product);
        
        // When
        Product result = productService.updateStock(1L, 20);
        
        // Then
        assertEquals(Integer.valueOf(20), result.getStockQuantity());
        verify(productRepository).findById(1L);
        verify(productRepository).save(product);
    }
    
    @Test
    void testAdjustStock() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(product);
        
        // When
        Product result = productService.adjustStock(1L, -3);
        
        // Then
        assertEquals(Integer.valueOf(7), result.getStockQuantity());
        verify(productRepository).findById(1L);
        verify(productRepository).save(product);
    }
    
    @Test
    void testAdjustStockInsufficientStock() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        
        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            productService.adjustStock(1L, -15);
        });
        
        assertEquals("Stock insuffisant pour le produit: Test Product", exception.getMessage());
        verify(productRepository).findById(1L);
        verify(productRepository, never()).save(any(Product.class));
    }
    
    @Test
    void testDeleteProduct() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(product);
        
        // When
        productService.deleteProduct(1L);
        
        // Then
        assertFalse(product.getActive());
        verify(productRepository).findById(1L);
        verify(productRepository).save(product);
    }
    
    @Test
    void testGetLowStockProducts() {
        // Given
        List<Product> lowStockProducts = Arrays.asList(product);
        when(productRepository.findLowStockProducts()).thenReturn(lowStockProducts);
        
        // When
        List<Product> result = productService.getLowStockProducts();
        
        // Then
        assertEquals(1, result.size());
        verify(productRepository).findLowStockProducts();
    }
}
