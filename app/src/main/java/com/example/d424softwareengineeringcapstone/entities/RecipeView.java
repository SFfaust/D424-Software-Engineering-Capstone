package com.example.d424softwareengineeringcapstone.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;


@Entity(tableName = "recipe_views")
public class RecipeView {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;
    private double oilAmountTotal;
    private String oilTypes;
    private SapType sapType;
    private double superfat;
    private double hardness;
    private double cleansing;
    private double bubblyLather;
    private double creamyLather;
    private double conditioning;
    private double iodine;
    private double ins;
    private double lye;

    public RecipeView() {
    }

    public RecipeView(String name,
                      double oilAmountTotal,
                      String oilTypes,
                      SapType sapType,
                      double superfat,
                      double hardness,
                      double cleansing,
                      double bubblyLather,
                      double creamyLather,
                      double conditioning,
                      double iodine,
                      double ins,
                      double lye) {
        this.name = name;
        this.oilAmountTotal = oilAmountTotal;
        this.oilTypes = oilTypes;
        this.sapType = sapType;
        this.superfat = superfat;
        this.hardness = hardness;
        this.cleansing = cleansing;
        this.bubblyLather = bubblyLather;
        this.creamyLather = creamyLather;
        this.conditioning = conditioning;
        this.iodine = iodine;
        this.ins = ins;
        this.lye = lye;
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

    public double getOilAmountTotal() {
        return oilAmountTotal;
    }

    public void setOilAmountTotal(double oilAmountTotal) {
        this.oilAmountTotal = oilAmountTotal;
    }

    public String getOilTypes() {
        return oilTypes;
    }

    public void setOilTypes(String oilTypes) {
        this.oilTypes = oilTypes;
    }

    public SapType getSapType() {
        return sapType;
    }

    public void setSapType(SapType sapType) {
        this.sapType = sapType;
    }

    public double getSuperfat() {
        return superfat;
    }

    public void setSuperfat(double superfat) {
        this.superfat = superfat;
    }

    public double getHardness() {
        return hardness;
    }

    public void setHardness(double hardness) {
        this.hardness = hardness;
    }

    public double getCleansing() {
        return cleansing;
    }

    public void setCleansing(double cleansing) {
        this.cleansing = cleansing;
    }

    public double getBubblyLather() {
        return bubblyLather;
    }

    public void setBubblyLather(double bubblyLather) {
        this.bubblyLather = bubblyLather;
    }

    public double getCreamyLather() {
        return creamyLather;
    }

    public void setCreamyLather(double creamyLather) {
        this.creamyLather = creamyLather;
    }

    public double getConditioning() {
        return conditioning;
    }

    public void setConditioning(double conditioning) {
        this.conditioning = conditioning;
    }

    public double getIodine() {
        return iodine;
    }

    public void setIodine(double iodine) {
        this.iodine = iodine;
    }

    public double getIns() {
        return ins;
    }

    public void setIns(double ins) {
        this.ins = ins;
    }

    public double getLye() {
        return lye;
    }

    public void setLye(double lye) {
        this.lye = lye;
    }

    @Override
    public String toString() {
        return "RecipeView{"
                + "id=" + id
                + ", name='" + name + '\''
                + ", oilAmountTotal=" + oilAmountTotal
                + ", oilTypes='" + oilTypes + '\''
                + ", sapType=" + sapType
                + ", superfat=" + superfat
                + ", hardness=" + hardness
                + ", cleansing=" + cleansing
                + ", bubblyLather=" + bubblyLather
                + ", creamyLather=" + creamyLather
                + ", conditioning=" + conditioning
                + ", iodine=" + iodine
                + ", ins=" + ins
                + ", lye=" + lye
                + '}';
    }
}
