package com.example.demo.service;

import com.example.demo.dao.ProductDao;
import com.example.demo.model.Product;
import com.example.demo.model.ProductPriceQuantityUpdate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductDao productDao;

    public ProductService(ProductDao productDao) {
        this.productDao = productDao;
    }

    public Product addProduct(Product product) {
        product.setProductId(null);
        return productDao.save(product);
    }

    public List<Product> getAllProducts() {
        return productDao.findAll();
    }

    public Product getProductById(Long productId) {
        return productDao.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Product not found with id: " + productId));
    }

    public Product updateProduct(Long productId, Product productDetails) {
        Product product = getProductById(productId);
        product.setProductName(productDetails.getProductName());
        product.setCategory(productDetails.getCategory());
        product.setPrice(productDetails.getPrice());
        product.setQuantity(productDetails.getQuantity());
        product.setBrand(productDetails.getBrand());
        product.setDescription(productDetails.getDescription());
        return productDao.save(product);
    }

    public Product updatePriceAndQuantity(Long productId, ProductPriceQuantityUpdate update) {
        Product product = getProductById(productId);
        product.setPrice(update.getPrice());
        product.setQuantity(update.getQuantity());
        return productDao.save(product);
    }

    public void deleteProduct(Long productId) {
        getProductById(productId);
        productDao.deleteById(productId);
    }

    public List<Product> getProductsByCategory(String category) {
        return productDao.findByCategory(category);
    }

    public List<Product> getLowStockProducts() {
        return productDao.findLowStock();
    }

    public BigDecimal getTotalInventoryValue() {
        return productDao.findAll().stream()
                .map(product -> product.getPrice().multiply(BigDecimal.valueOf(product.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
