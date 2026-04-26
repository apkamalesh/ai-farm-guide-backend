package com.aifarmguide.service;

import com.aifarmguide.dto.ProductRequest;
import com.aifarmguide.dto.ProductResponse;
import com.aifarmguide.model.Product;
import com.aifarmguide.model.User;
import com.aifarmguide.repository.ProductRepository;
import com.aifarmguide.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired private ProductRepository productRepository;
    @Autowired private UserRepository userRepository;

    public ProductResponse addProduct(ProductRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = Product.builder()
                .farmerName(request.getFarmerName())
                .state(request.getState())
                .city(request.getCity())
                .category(request.getCategory())
                .productName(request.getProductName())
                .farmerPhone(request.getFarmerPhone())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .user(user)
                .build();

        product = productRepository.save(product);
        return toResponse(product);
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<ProductResponse> filterProducts(String category, String state, String city,
                                                 Double minPrice, Double maxPrice,
                                                 Integer minQty, Integer maxQty,
                                                 String search, String sortBy) {
        List<Product> products = productRepository.filterProducts(
                category, state, city, minPrice, maxPrice, minQty, maxQty, search);

        // Sorting
        if (sortBy != null) {
            switch (sortBy) {
                case "price_asc"  -> products.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
                case "price_desc" -> products.sort((a, b) -> Double.compare(b.getPrice(), a.getPrice()));
                case "qty_asc"    -> products.sort((a, b) -> Integer.compare(a.getQuantity(), b.getQuantity()));
                case "qty_desc"   -> products.sort((a, b) -> Integer.compare(b.getQuantity(), a.getQuantity()));
                case "newest"     -> products.sort((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()));
            }
        }

        return products.stream().map(this::toResponse).collect(Collectors.toList());
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return toResponse(product);
    }

    public ProductResponse updateProduct(Long id, ProductRequest request, String username) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (!product.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized to update this product");
        }

        product.setFarmerName(request.getFarmerName());
        product.setState(request.getState());
        product.setCity(request.getCity());
        product.setCategory(request.getCategory());
        product.setProductName(request.getProductName());
        product.setFarmerPhone(request.getFarmerPhone());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());

        return toResponse(productRepository.save(product));
    }

    public void deleteProduct(Long id, String username) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (!product.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Unauthorized to delete this product");
        }
        productRepository.delete(product);
    }

    public List<String> getDistinctStates() {
        return productRepository.findDistinctStates();
    }

    public List<String> getDistinctCitiesByState(String state) {
        return productRepository.findDistinctCitiesByState(state);
    }

    public List<String> getDistinctCategories() {
        return productRepository.findDistinctCategories();
    }

    public List<ProductResponse> getMyProducts(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return productRepository.findByUserId(user.getId())
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    private ProductResponse toResponse(Product p) {
        return ProductResponse.builder()
                .id(p.getId())
                .farmerName(p.getFarmerName())
                .state(p.getState())
                .city(p.getCity())
                .category(p.getCategory())
                .productName(p.getProductName())
                .farmerPhone(p.getFarmerPhone())
                .price(p.getPrice())
                .quantity(p.getQuantity())
                .createdAt(p.getCreatedAt())
                .build();
    }
}
