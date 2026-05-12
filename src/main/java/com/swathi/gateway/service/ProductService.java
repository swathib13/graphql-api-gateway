package com.swathi.gateway.service;

import com.swathi.gateway.model.Product;
import com.swathi.gateway.model.Category;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class ProductService {

    @PersistenceContext
    private EntityManager em;

    @Cacheable("products")
    public Page<Product> getProducts(int page, int size) {
        var query = em.createQuery("SELECT p FROM Product p", Product.class);
        query.setFirstResult(page * size);
        query.setMaxResults(size);
        long total = (long) em.createQuery("SELECT COUNT(p) FROM Product p").getSingleResult();
        return new org.springframework.data.domain.PageImpl<>(
            query.getResultList(), PageRequest.of(page, size), total);
    }

    @Cacheable(value = "product", key = "#id")
    public Product getProduct(Long id) {
        return em.find(Product.class, id);
    }

    @Transactional
    public Product createProduct(Map<String, Object> input) {
        Product p = new Product();
        p.setName((String) input.get("name"));
        p.setDescription((String) input.get("description"));
        p.setPrice(((Number) input.get("price")).doubleValue());
        Long catId = Long.valueOf(input.get("categoryId").toString());
        p.setCategory(em.find(Category.class, catId));
        em.persist(p);
        return p;
    }
}
