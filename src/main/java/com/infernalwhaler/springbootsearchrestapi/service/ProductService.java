package com.infernalwhaler.springbootsearchrestapi.service;

import com.infernalwhaler.springbootsearchrestapi.model.Product;

import java.util.List;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

public interface ProductService {

    List<Product> searchProducts(final String query);

    Product createProduct(Product product);
}
