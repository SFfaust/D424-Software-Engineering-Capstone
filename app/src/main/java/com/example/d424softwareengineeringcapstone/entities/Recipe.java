package com.example.d424softwareengineeringcapstone.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "recipes")
public class Recipe {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;
    private SapType sapType;
    private double oilAmountTotal;
    private double superfatValue;
    private String oilTypes;

    private Double waterPercentage;

    public Recipe() {
    }

    public Recipe(String name, SapType sapType, double oilAmountTotal, double superfatValue, String oilTypes, Double waterPercentage) {
        this.name = name;
        this.sapType = sapType;
        this.oilAmountTotal = oilAmountTotal;
        this.superfatValue = superfatValue;
        this.oilTypes = oilTypes;
        this.waterPercentage = waterPercentage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SapType getSapType() {
        return sapType;
    }

    public void setSapType(SapType sapType) {
        this.sapType = sapType;
    }

    public double getOilAmountTotal() {
        return oilAmountTotal;
    }

    public void setOilAmountTotal(double oilAmountTotal) {
        this.oilAmountTotal = oilAmountTotal;
    }

    public double getSuperfatValue() {
        return superfatValue;
    }

    public void setSuperfatValue(double superfatValue) {
        this.superfatValue = superfatValue;
    }

    public String getOilTypes() {
        return oilTypes;
    }

    public void setOilTypes(String oilTypes) {
        this.oilTypes = oilTypes;
    }

    public Double getWaterPercentage() {
        return waterPercentage;
    }

    public void setWaterPercentage(Double waterPercentage) {
        this.waterPercentage = waterPercentage;
    }

    @Override
    public String toString() {
        return "Recipe{"
                + "id=" + id
                + ", name='" + name + '\''
                + ", sapType=" + sapType
                + ", oilAmountTotal=" + oilAmountTotal
                + ", superfatValue=" + superfatValue
                + ", oilTypes='" + oilTypes + '\''
                + ", waterPercentage=" + waterPercentage
                + '}';
    }
}