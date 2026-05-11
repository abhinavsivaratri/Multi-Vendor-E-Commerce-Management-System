package com.ooad.ecommerce.service;

import com.ooad.ecommerce.model.*;
import com.ooad.ecommerce.repository.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    public ProductService(ProductRepository productRepository, InventoryRepository inventoryRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional
    public Product addProduct(Product product) {
        Product savedProduct = productRepository.save(product);

        if (savedProduct.getInventory() == null) {
            Inventory inventory = new Inventory();
            inventory.setProduct(savedProduct);
            inventory.setQuantityInStock(savedProduct.getStock());
            inventory.setReorderLevel(5);
            Inventory savedInventory = inventoryRepository.save(inventory);
            savedProduct.setInventory(savedInventory);
            savedProduct = productRepository.save(savedProduct);
        }

        return savedProduct;
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public List<Product> findAllActive() {
        return productRepository.findByActiveTrue();
    }

    public List<Product> findBySeller(Seller seller) {
        return productRepository.findBySeller(seller);
    }

    @Transactional
    public Product updateProduct(Product product) {
        Product savedProduct = productRepository.save(product);
        if (savedProduct.getInventory() != null) {
            Inventory inventory = savedProduct.getInventory();
            inventory.setProduct(savedProduct);
            inventory.setQuantityInStock(savedProduct.getStock());
            inventoryRepository.save(inventory);
        }
        return savedProduct;
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> searchByPriceRange(double min, double max) {
        return productRepository.findByActiveTrueAndPriceBetween(min, max);
    }
}
