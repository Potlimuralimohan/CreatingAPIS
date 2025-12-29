package com.example.PracticeSpringBoot.Controllers;


import com.example.PracticeSpringBoot.Dtos.ProductNotFoundExceptionDto;
import com.example.PracticeSpringBoot.Models.Product;
import com.example.PracticeSpringBoot.Services.ProductService;
import com.example.PracticeSpringBoot.Services.TokenService;
import com.example.PracticeSpringBoot.exceptions.ProductNotFoundException;
import org.hibernate.cache.spi.access.UnknownAccessTypeException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.management.InstanceNotFoundException;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    ProductService productService;
    TokenService tokenService;

    public ProductController(ProductService productService, TokenService tokenService) {
        this.productService = productService;
        this.tokenService = tokenService;
    }

    @GetMapping("/{id}")

    public Product getProductById(
            @RequestHeader("Token") String token,
            @PathVariable("id") Long id) throws ProductNotFoundException {

        if(!tokenService.validateToken(token)) {
            throw new UnknownAccessTypeException("User is not authorized to access this resource");
        }

        Product product = null;
        //try {
            product = productService.getProductById(id);
//        } catch (InstanceNotFoundException e) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
        ResponseEntity<Product> productResponseEntity;
//        if(product == null) {
//            productResponseEntity = new ResponseEntity<>(HttpStatus.NOT_FOUND);
//            return productResponseEntity;
//        }
//        productResponseEntity = new ResponseEntity<>(product, HttpStatus.OK);
//        return productResponseEntity;
        return product;
    }

    @GetMapping()
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PutMapping("{id}")
    public Product replaceProduct(@PathVariable("id") Long id, @RequestBody Product product) {
        return productService.replaceProduct(id,product);
    }

//    @ExceptionHandler(ProductNotFoundException.class)
//    public ResponseEntity<ProductNotFoundExceptionDto> handleInstanceNotFoundException(ProductNotFoundException exception) {
//
//        ProductNotFoundExceptionDto productNotFoundExceptionDto = new ProductNotFoundExceptionDto();
//        productNotFoundExceptionDto.setErrorCode(exception.getId());
//        productNotFoundExceptionDto.setMessage(exception.getMessage());
//        return new ResponseEntity<>(productNotFoundExceptionDto, HttpStatus.NOT_FOUND);
//    }
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }
}
