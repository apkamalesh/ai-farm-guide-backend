package com.aifarmguide.repository;

import com.aifarmguide.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);
    List<Product> findByState(String state);
    List<Product> findByStateAndCity(String state, String city);
    List<Product> findByUserId(Long userId);

    @Query("SELECT DISTINCT p.state FROM Product p ORDER BY p.state")
    List<String> findDistinctStates();

    @Query("SELECT DISTINCT p.city FROM Product p WHERE p.state = :state ORDER BY p.city")
    List<String> findDistinctCitiesByState(@Param("state") String state);

    @Query("SELECT DISTINCT p.category FROM Product p ORDER BY p.category")
    List<String> findDistinctCategories();

    @Query("""
        SELECT p FROM Product p
        WHERE (:category IS NULL OR p.category = :category)
          AND (:state    IS NULL OR p.state    = :state)
          AND (:city     IS NULL OR p.city     = :city)
          AND (:minPrice IS NULL OR p.price   >= :minPrice)
          AND (:maxPrice IS NULL OR p.price   <= :maxPrice)
          AND (:minQty   IS NULL OR p.quantity >= :minQty)
          AND (:maxQty   IS NULL OR p.quantity <= :maxQty)
          AND (:search   IS NULL OR LOWER(p.productName) LIKE LOWER(CONCAT('%', :search, '%')))
    """)
    List<Product> filterProducts(
        @Param("category") String category,
        @Param("state")    String state,
        @Param("city")     String city,
        @Param("minPrice") Double minPrice,
        @Param("maxPrice") Double maxPrice,
        @Param("minQty")   Integer minQty,
        @Param("maxQty")   Integer maxQty,
        @Param("search")   String search
    );
}
