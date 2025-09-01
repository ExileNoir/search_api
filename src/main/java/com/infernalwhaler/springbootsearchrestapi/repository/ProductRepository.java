package com.infernalwhaler.springbootsearchrestapi.repository;

import com.infernalwhaler.springbootsearchrestapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p " +
            "WHERE p.name LIKE CONCAT('%', :query, '%') " +
            "OR p.description LIKE CONCAT('%', :query, '%') ")
    List<Product> searchProducts(final String query);

    @Query(value = "SELECT * FROM products p " +
            "WHERE p.name LIKE CONCAT('%', :query, '%') " +
            "OR p.description LIKE CONCAT('%', :query, '%') ", nativeQuery = true)
    List<Product> searchProductsSQL(final String query);
}
