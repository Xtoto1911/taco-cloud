package com.example.taco_cloud.repository;

import com.example.taco_cloud.domain.Ingredient;
import com.example.taco_cloud.mapper.IngredientRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcIngredientRepository implements IngredientRepository {
    private final JdbcTemplate jdbcTemplate;
    private final IngredientRowMapper mapRowToIngredient;

    @Autowired
    public JdbcIngredientRepository(JdbcTemplate jdbcTemplate, IngredientRowMapper mapRowToIngredient) {
        this.jdbcTemplate = jdbcTemplate;
        this.mapRowToIngredient = mapRowToIngredient;
    }

    @Override
    public Iterable<Ingredient> findAll() {
        return jdbcTemplate.query(
                "select id, name, type from Ingredient",
                mapRowToIngredient
        );
    }

    @Override
    public Optional<Ingredient> findById(String id) {
        List<Ingredient> result = jdbcTemplate.query(
                "select id, name, type from Ingredient where id=?",
                mapRowToIngredient,
                id
        );

        return result.isEmpty() ?
                Optional.empty() :
                Optional.of(result.get(0));
    }

    @Override
    public Ingredient save(Ingredient ingredient) {
        jdbcTemplate.update(
                "insert into Ingredient (id, name, type) values(?, ?, ?)",
                ingredient.getId(),
                ingredient.getName(),
                ingredient.getType().toString()
        );

        return ingredient;
    }
}
