package com.example.d424softwareengineeringcapstone.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;


@Entity(
        tableName = "recipe_oils",
        primaryKeys = {"recipeId", "oilId"},
        indices = {@Index("oilId")},
        foreignKeys = {
                @ForeignKey(
                        entity = Recipe.class,
                        parentColumns = "id",
                        childColumns = "recipeId",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Oil.class,
                        parentColumns = "id",
                        childColumns = "oilId",
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class RecipeOil {

    private int recipeId;
    private int oilId;
    private double percentage;

    public RecipeOil() {
    }

    public RecipeOil(int recipeId, int oilId, double percentage) {
        this.recipeId = recipeId;
        this.oilId = oilId;
        this.percentage = percentage;
    }

    public int getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(int recipeId) {
        this.recipeId = recipeId;
    }

    public int getOilId() {
        return oilId;
    }

    public void setOilId(int oilId) {
        this.oilId = oilId;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return "RecipeOil{"
                + "recipeId=" + recipeId
                + ", oilId=" + oilId
                + ", percentage=" + percentage
                + '}';
    }
}