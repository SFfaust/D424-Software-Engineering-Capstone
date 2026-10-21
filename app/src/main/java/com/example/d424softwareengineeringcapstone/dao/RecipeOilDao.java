package com.example.d424softwareengineeringcapstone.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;

import com.example.d424softwareengineeringcapstone.entities.RecipeOil;

import java.util.List;

@Dao
public interface RecipeOilDao {

    @Insert
    void insert(RecipeOil recipeOil);

    @Insert
    void insertAll(List<RecipeOil> recipeOils);

    @Query("SELECT * FROM recipe_oils WHERE recipeId = :recipeId")
    List<RecipeOil> getRecipeOilsByRecipeId(int recipeId);

    @Query("DELETE FROM recipe_oils WHERE recipeId = :recipeId")
    void deleteRecipeOilsByRecipeId(int recipeId);
}