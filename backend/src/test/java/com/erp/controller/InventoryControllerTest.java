package com.erp.controller;

import com.erp.dto.ProductDto;
import com.erp.entity.Product;
import com.erp.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(InventoryController.class)
class InventoryControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private ProductService productService;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    private Product product;
    private ProductDto productDto;
    
    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        product.setSku("TEST001");
        product.setPrice(new BigDecimal("99.99"));
        product.setStockQuantity(10);
        product.setActive(true);
        
        productDto = new ProductDto();
        productDto.setId(1L);
        productDto.setName("Test Product");
        productDto.setSku("TEST001");
        productDto.setPrice(new BigDecimal("99.99"));
        productDto.setStockQuantity(10);
        productDto.setActive(true);
    }
    
    @Test
    @WithMockUser
    void testGetAllProducts() throws Exception {
        // Given
        Page<Product> page = new PageImpl<>(Arrays.asList(product));
        when(productService.getAllProducts(any(PageRequest.class))).thenReturn(page);
        
        // When & Then
        mockMvc.perform(get("/inventory/products")
                .param("page", "0")
                .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].name").value("Test Product"))
                .andExpect(jsonPath("$.content[0].sku").value("TEST001"));
    }
    
    @Test
    @WithMockUser
    void testGetProductById() throws Exception {
        // Given
        when(productService.getProductById(1L)).thenReturn(Optional.of(product));
        
        // When & Then
        mockMvc.perform(get("/inventory/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Product"))
                .andExpect(jsonPath("$.sku").value("TEST001"));
    }
    
    @Test
    @WithMockUser
    void testGetProductByIdNotFound() throws Exception {
        // Given
        when(productService.getProductById(1L)).thenReturn(Optional.empty());
        
        // When & Then
        mockMvc.perform(get("/inventory/products/1"))
                .andExpect(status().isNotFound());
    }
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testCreateProduct() throws Exception {
        // Given
        when(productService.saveProduct(any(Product.class))).thenReturn(product);
        
        // When & Then
        mockMvc.perform(post("/inventory/products")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Test Product"))
                .andExpect(jsonPath("$.sku").value("TEST001"));
    }
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testUpdateProduct() throws Exception {
        // Given
        when(productService.updateProduct(eq(1L), any(Product.class))).thenReturn(product);
        
        // When & Then
        mockMvc.perform(put("/inventory/products/1")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Product"));
    }
    
    @Test
    @WithMockUser(roles = "ADMIN")
    void testDeleteProduct() throws Exception {
        // When & Then
        mockMvc.perform(delete("/inventory/products/1")
                .with(csrf()))
                .andExpect(status().isNoContent());
    }
    
    @Test
    @WithMockUser
    void testGetLowStockProducts() throws Exception {
        // Given
        when(productService.getLowStockProducts()).thenReturn(Arrays.asList(product));
        
        // When & Then
        mockMvc.perform(get("/inventory/products/low-stock"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Test Product"));
    }
    
    @Test
    @WithMockUser(roles = "MANAGER")
    void testUpdateStock() throws Exception {
        // Given
        when(productService.updateStock(1L, 20)).thenReturn(product);
        
        // When & Then
        mockMvc.perform(put("/inventory/products/1/stock")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"quantity\": 20}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Product"));
    }
}
