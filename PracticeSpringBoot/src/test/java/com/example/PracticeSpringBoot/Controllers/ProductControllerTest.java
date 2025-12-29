package com.example.PracticeSpringBoot.Controllers;

import com.example.PracticeSpringBoot.Models.Product;
import com.example.PracticeSpringBoot.Services.FakeStoreProductService;
import com.example.PracticeSpringBoot.Services.ProductService;
import com.example.PracticeSpringBoot.exceptions.ProductNotFoundException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

//@SpringBootTest
class ProductControllerTest {

   // @Autowired
    ProductController productController;

    //@MockitoBean
    ProductService productService;



//    @Test
//    void getProductById() throws ProductNotFoundException {
//        //Arrange
//        long productId = 1L;
//        Product product=new Product();
//        product.setId(1L);
//        product.setTitle("Test Product");
//
//        when(productService.getProductById(1L)).thenReturn(product);
//
//        //Act
//        Product p=productController.getProductById(productId);
//
//        //Assert
//        Assertions.assertEquals("Test Product",p.getTitle());
//    }
//
//    @Test
//    void getProductByIdThrowsException() throws ProductNotFoundException {
//        //Arrange
//        long productId = 1L;
//        Product product=new Product();
//        product.setId(1L);
//        product.setTitle("Test Product");
//
//        when(productService.getProductById(1L)).
//                thenThrow(ProductNotFoundException.class);
//
//        //Act
//        Assertions.assertThrows(ProductNotFoundException.class,
//                ()->productController.getProductById(productId));
//
//    }
}