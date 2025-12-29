package com.example.PracticeSpringBoot.repos;

import com.example.PracticeSpringBoot.Models.Category;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends CrudRepository<Category, Long> {

}
