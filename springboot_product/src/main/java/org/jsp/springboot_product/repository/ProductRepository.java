package org.jsp.springboot_product.repository;

import org.jsp.springboot_product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
