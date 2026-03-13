package com.dam.gestion.service;


import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

import com.dam.gestion.entity.Product;
import com.dam.gestion.repository.ProductRepository;

@Service
@AllArgsConstructor
public class ProductService {

    
    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produit introuvable : " + id));
    }

    public List<Product> getLowStockProducts(int threshold) {
        return productRepository.findByQuantityLessThan(threshold);
    }

    
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product updated) {
        Product existing = getProductById(id);
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setPrice(updated.getPrice());
        existing.setQuantity(updated.getQuantity());
        existing.setCategory(updated.getCategory());
        return productRepository.save(existing);
    }

    public void updateStock(Long id, int quantityChange) {
        Product product = getProductById(id);
        int newQty = product.getQuantity() + quantityChange;
        if (newQty < 0) throw new IllegalArgumentException("Stock insuffisant");
        product.setQuantity(newQty);
        productRepository.save(product);
    }
 
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}