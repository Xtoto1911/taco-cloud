package com.example.taco_cloud.utils;

import com.example.taco_cloud.domain.Ingredient;
import com.example.taco_cloud.domain.IngredientUDT;
import com.example.taco_cloud.domain.Taco;
import com.example.taco_cloud.domain.TacoUDT;


import java.util.List;
import java.util.stream.Collectors;

public class TacoUDRUtils {

    public static TacoUDT toTacoUDT(Taco taco) {
        return new TacoUDT(taco.getName(), taco.getIngredients());
    }

    public static List<IngredientUDT> toIngredientUDTs(List<Ingredient> ingredients) {
        return ingredients.stream()
                .map(ingredient -> toIngredientUDT(ingredient))
                .collect(Collectors.toList());
    }

    public static IngredientUDT toIngredientUDT(Ingredient ingredient) {
        return new IngredientUDT(ingredient.getName(), ingredient.getType());
    }
}