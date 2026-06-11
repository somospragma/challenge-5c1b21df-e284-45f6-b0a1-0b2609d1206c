package com.ecommerce.product;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ProductServiceTest {
    @Autowired
    private ProductService productService;
    @Test
    public void testCreateProduct() {
        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(100.0);
        product.setDescription("Test Description");
        product.setCategory("Test Category");
        Product savedProduct = productService.createProduct(product);
        assert savedProduct!= null;
        assert savedProduct.getId()!= null;
    }
}