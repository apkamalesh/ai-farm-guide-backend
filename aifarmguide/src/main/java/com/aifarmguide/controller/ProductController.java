package com.aifarmguide.controller;

import com.aifarmguide.dto.*;
import com.aifarmguide.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // GET /api/products — list all or filtered
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer minQty,
            @RequestParam(required = false) Integer maxQty,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String sortBy) {

        List<ProductResponse> products = productService.filterProducts(
                category, state, city, minPrice, maxPrice, minQty, maxQty, search, sortBy);
        return ResponseEntity.ok(ApiResponse.success(products));
    }

    // GET /api/products/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(productService.getProductById(id)));
    }

    // POST /api/products — add product (auth required)
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> addProduct(
            @Valid @RequestBody ProductRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        ProductResponse response = productService.addProduct(request, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Product added successfully", response));
    }

    // PUT /api/products/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        ProductResponse response = productService.updateProduct(id, request, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Product updated", response));
    }

    // DELETE /api/products/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        productService.deleteProduct(id, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Product deleted", null));
    }

    // GET /api/products/my — current user's products
    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getMyProducts(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(productService.getMyProducts(userDetails.getUsername())));
    }

    // GET /api/products/meta — states, cities, categories for filter dropdowns
    @GetMapping("/meta")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getMeta(
            @RequestParam(required = false) String state) {
        Map<String, Object> meta = Map.of(
                "states", productService.getDistinctStates(),
                "cities", state != null ? productService.getDistinctCitiesByState(state) : List.of(),
                "categories", productService.getDistinctCategories()
        );
        return ResponseEntity.ok(ApiResponse.success(meta));
    }
}
