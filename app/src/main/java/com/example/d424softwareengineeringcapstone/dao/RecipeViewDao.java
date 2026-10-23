package com.example.d424softwareengineeringcapstone.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;
import androidx.room.Update;

import com.example.d424softwareengineeringcapstone.entities.RecipeView;

import java.util.List;

@Dao
public interface RecipeViewDao {

    @Insert
    long insert(RecipeView recipeView);

    @Query("SELECT * FROM recipe_views ORDER BY name ASC")
    List<RecipeView> getAllRecipeViews();

    @Query("SELECT * FROM recipe_views WHERE id = :id")
    RecipeView getRecipeViewById(int id);

    @Update
    int update(RecipeView recipeView);

    @Delete
    int delete(RecipeView recipeView);

    @Query("DELETE FROM recipe_views WHERE name = :name")
    int deleteByRecipeName(String name);
}
