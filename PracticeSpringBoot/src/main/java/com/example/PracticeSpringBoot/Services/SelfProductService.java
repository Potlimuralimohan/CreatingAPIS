package com.example.PracticeSpringBoot.Services;

import com.example.PracticeSpringBoot.Models.Category;
import com.example.PracticeSpringBoot.Models.Product;
import com.example.PracticeSpringBoot.Projections.ProductTitleAndDescription;
import com.example.PracticeSpringBoot.exceptions.ProductNotFoundException;
import com.example.PracticeSpringBoot.repos.CategoryRepo;
import com.example.PracticeSpringBoot.repos.ProductRepo;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
@Service("SelfProductService")
@Primary

public class SelfProductService implements ProductService {

    ProductRepo productRepo;

    private final CategoryRepo categoryRepo;

    public SelfProductService(ProductRepo productRepo, CategoryRepo categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }
    @Override
    public Product getProductById(Long id) throws ProductNotFoundException {
//        ProductTitleAndDescription productTitleAndDescription = productRepo.getProductTitleAndDesc(id);
//        System.out.println("Projection "+productTitleAndDescription.getTitle()+" "+productTitleAndDescription.getDescription());
//
//        return productRepo.findById(id).get();
        //return productRepo.getProductTitleAndDesc(id);
        return productRepo.findById(id).get();
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product replaceProduct(Long id, Product product) {
        return null;
    }

    @Override
    public Product createProduct(Product product) {
//        Category category = product.getCategory();
//        if(category.getId() == null){
//            Category savedCategory=categoryRepo.save(category);
//            product.setCategory(savedCategory);
//        }else {
//            //we should check if category is valid or not
//
//        }
        return productRepo.save(product);
    }
}
