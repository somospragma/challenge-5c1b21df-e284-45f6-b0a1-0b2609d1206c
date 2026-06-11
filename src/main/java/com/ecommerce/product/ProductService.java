package com.ecommerce.product;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    public Product createProduct(Product product) {
        // Implementar lógica de negocio y validaciones
        return productRepository.save(product);
    }
    public Product updateProduct(Product product) {
        // Implementar lógica de negocio y validaciones
        return productRepository.save(product);
    }
    public Product getProductById(Long id) {
        // Implementar lógica de negocio y validaciones
        return productRepository.findById(id).orElse(null);
    }
}