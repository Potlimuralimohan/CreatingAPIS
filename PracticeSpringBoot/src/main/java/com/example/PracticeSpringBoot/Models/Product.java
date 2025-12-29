package com.example.PracticeSpringBoot.Models;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Product extends BaseModel {
    String description;
    Double price;
    @ManyToOne(cascade = CascadeType.PERSIST)
    Category category;
//    @ManyToMany(mappedBy = "productList")
//    List<Category> categoryList;

//    @ManyToOne
//    //@JoinColumn
//    Category category;

}
