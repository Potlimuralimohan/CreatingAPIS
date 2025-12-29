package com.example.PracticeSpringBoot.Services;

import com.example.PracticeSpringBoot.Models.Product;
import com.example.PracticeSpringBoot.exceptions.ProductNotFoundException;

import javax.management.InstanceNotFoundException;
import java.util.List;

public interface ProductService {

    Product getProductById(Long id) throws ProductNotFoundException;

    List<Product> getAllProducts();

    Product replaceProduct(Long id, Product product);

    Product createProduct(Product product);
}
