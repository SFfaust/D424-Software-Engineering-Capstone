package com.example.d424softwareengineeringcapstone.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "oils")
public class Oil {
    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;
    private double sapValueKoh;
    private double sapValueNaoh;
    private double iodineValue;
    private double ins;
    private double lauric;
    private double myristic;
    private double palmitic;
    private double stearic;
    private double ricinoleic;
    private double oleic;
    private double linoleic;
    private double linolenic;
    private double lyeKoh;
    private double lyeNaoh;

    public Oil() {
    }

    public Oil(String name,
               double sapValueKoh,
               double sapValueNaoh,
               double iodineValue,
               double ins,
               double lauric,
               double myristic,
               double palmitic,
               double stearic,
               double ricinoleic,
               double oleic,
               double linoleic,
               double linolenic,
               double lyeKoh,
               double lyeNaoh) {
        this.name = name;
        this.sapValueKoh = sapValueKoh;
        this.sapValueNaoh = sapValueNaoh;
        this.iodineValue = iodineValue;
        this.ins = ins;
        this.lauric = lauric;
        this.myristic = myristic;
        this.palmitic = palmitic;
        this.stearic = stearic;
        this.ricinoleic = ricinoleic;
        this.oleic = oleic;
        this.linoleic = linoleic;
        this.linolenic = linolenic;
        this.lyeKoh = lyeKoh;
        this.lyeNaoh = lyeNaoh;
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

    public double getSapValueKoh() {
        return sapValueKoh;
    }

    public void setSapValueKoh(double sapValueKoh) {
        this.sapValueKoh = sapValueKoh;
    }

    public double getSapValueNaoh() {
        return sapValueNaoh;
    }

    public void setSapValueNaoh(double sapValueNaoh) {
        this.sapValueNaoh = sapValueNaoh;
    }

    public double getIodineValue() {
        return iodineValue;
    }

    public void setIodineValue(double iodineValue) {
        this.iodineValue = iodineValue;
    }

    public double getIns() {
        return ins;
    }

    public void setIns(double ins) {
        this.ins = ins;
    }

    public double getLauric() {
        return lauric;
    }

    public void setLauric(double lauric) {
        this.lauric = lauric;
    }

    public double getMyristic() {
        return myristic;
    }

    public void setMyristic(double myristic) {
        this.myristic = myristic;
    }

    public double getPalmitic() {
        return palmitic;
    }

    public void setPalmitic(double palmitic) {
        this.palmitic = palmitic;
    }

    public double getStearic() {
        return stearic;
    }

    public void setStearic(double stearic) {
        this.stearic = stearic;
    }

    public double getRicinoleic() {
        return ricinoleic;
    }

    public void setRicinoleic(double ricinoleic) {
        this.ricinoleic = ricinoleic;
    }

    public double getOleic() {
        return oleic;
    }

    public void setOleic(double oleic) {
        this.oleic = oleic;
    }

    public double getLinoleic() {
        return linoleic;
    }

    public void setLinoleic(double linoleic) {
        this.linoleic = linoleic;
    }

    public double getLinolenic() {
        return linolenic;
    }

    public void setLinolenic(double linolenic) {
        this.linolenic = linolenic;
    }

    public double getLyeKoh() {
        return lyeKoh;
    }

    public void setLyeKoh(double lyeKoh) {
        this.lyeKoh = lyeKoh;
    }

    public double getLyeNaoh() {
        return lyeNaoh;
    }

    public void setLyeNaoh(double lyeNaoh) {
        this.lyeNaoh = lyeNaoh;
    }
}
