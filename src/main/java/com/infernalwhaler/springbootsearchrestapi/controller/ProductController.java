package com.infernalwhaler.springbootsearchrestapi.controller;

import com.infernalwhaler.springbootsearchrestapi.model.Product;
import com.infernalwhaler.springbootsearchrestapi.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> getProducts(@RequestParam("query") final String query) {
        return new ResponseEntity<>(productService.searchProducts(query), HttpStatus.OK);
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }
}
