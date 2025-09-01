package com.infernalwhaler.springbootsearchrestapi.service.impl;

import com.infernalwhaler.springbootsearchrestapi.model.Product;
import com.infernalwhaler.springbootsearchrestapi.repository.ProductRepository;
import com.infernalwhaler.springbootsearchrestapi.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> searchProducts(final String query) {
        return productRepository.searchProducts(query);
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
}
