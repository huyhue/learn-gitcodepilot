package com.example.copilot.service.repository;

import com.example.copilot.core.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p " +
           "WHERE (:keyword IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:categoryId IS NULL OR p.category.id = :categoryId) " +
           "AND (:minPrice IS NULL OR p.price >= :minPrice) " +
           "AND (:maxPrice IS NULL OR p.price <= :maxPrice)")
    Page<Product> searchProducts(@Param("keyword") String keyword,
                                 @Param("categoryId") Long categoryId,
                                 @Param("minPrice") BigDecimal minPrice,
                                 @Param("maxPrice") BigDecimal maxPrice,
                                 Pageable pageable);

    // Advanced challenge (Optional): Implement a native SQL query in one of the repositories to generate a simple report, e.g., "Top 5 best-selling products".
    @Query(value = "SELECT p.* FROM products p " +
                   "JOIN order_items oi ON p.id = oi.product_id " +
                   "GROUP BY p.id " +
                   "ORDER BY SUM(oi.quantity) DESC " +
                   "LIMIT 5", nativeQuery = true)
    List<Product> findTop5BestSellingProducts();
}
