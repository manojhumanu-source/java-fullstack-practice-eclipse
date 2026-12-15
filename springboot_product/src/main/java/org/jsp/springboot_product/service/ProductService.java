package org.jsp.springboot_product.service;

import java.util.List;
import org.jsp.springboot_product.entity.Product;
import org.jsp.springboot_product.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) { this.repository = repository; }
    public Product save(Product product) { return repository.save(product); }
    public List<Product> saveAll(List<Product> products) { return repository.saveAll(products); }
    public List<Product> findAll() { return repository.findAll(); }
    public Product findById(Integer id) { return repository.findById(id).orElse(null); }
    public Product update(Product product) { return repository.save(product); }
    public Product partialUpdate(Integer id, Product changes) {
        Product current = findById(id);
        if (current == null) return null;
        if (changes.getName() != null) current.setName(changes.getName());
        if (changes.getDescription() != null) current.setDescription(changes.getDescription());
        if (changes.getPrice() != null) current.setPrice(changes.getPrice());
        if (changes.getQuantity() != null) current.setQuantity(changes.getQuantity());
        return repository.save(current);
    }
    public void deleteById(Integer id) { repository.deleteById(id); }
    public void deleteAll() { repository.deleteAll(); }
}
