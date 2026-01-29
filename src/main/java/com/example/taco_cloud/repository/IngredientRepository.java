package com.example.taco_cloud.repository;

import com.example.taco_cloud.domain.Ingredient;
import org.springframework.data.repository.CrudRepository;


public interface IngredientRepository extends CrudRepository<Ingredient, String> {

}
