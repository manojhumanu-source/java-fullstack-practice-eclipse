package org.jsp.springboot_product.controller;

import java.util.List;
import org.jsp.springboot_product.entity.Product;
import org.jsp.springboot_product.service.ProductService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }
    @PostMapping("/save")
    public Product save(@RequestBody Product product) { return service.save(product); }
    @PostMapping("/saveall")
    public List<Product> saveAll(@RequestBody List<Product> products) { return service.saveAll(products); }
    @GetMapping("/fetch")
    public List<Product> findAll() { return service.findAll(); }
    @GetMapping("/fetch/{id}")
    public Product findById(@PathVariable Integer id) { return service.findById(id); }
    @PutMapping("/update")
    public Product update(@RequestBody Product product) { return service.update(product); }
    @PatchMapping("/partial/{id}")
    public Product partialUpdate(@PathVariable Integer id, @RequestBody Product changes) { return service.partialUpdate(id, changes); }
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Integer id) { service.deleteById(id); }
    @DeleteMapping("/delall")
    public void deleteAll() { service.deleteAll(); }
}
