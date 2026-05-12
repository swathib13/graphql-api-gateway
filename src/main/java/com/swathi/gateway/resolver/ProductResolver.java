package com.swathi.gateway.resolver;

import com.swathi.gateway.model.Product;
import com.swathi.gateway.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class ProductResolver {

    private final ProductService productService;

    public ProductResolver(ProductService productService) {
        this.productService = productService;
    }

    @QueryMapping
    public Map<String, Object> products(@Argument int page, @Argument int size) {
        Page<Product> result = productService.getProducts(page, size);
        return Map.of(
            "content", result.getContent(),
            "totalPages", result.getTotalPages(),
            "totalElements", result.getTotalElements(),
            "currentPage", result.getNumber()
        );
    }

    @QueryMapping
    public Product product(@Argument Long id) {
        return productService.getProduct(id);
    }

    @MutationMapping
    public Product createProduct(@Argument Map<String, Object> input) {
        return productService.createProduct(input);
    }
}
