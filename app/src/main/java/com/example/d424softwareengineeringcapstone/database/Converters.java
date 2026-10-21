package com.example.d424softwareengineeringcapstone.database;

import androidx.room.TypeConverter;

import com.example.d424softwareengineeringcapstone.entities.SapType;

public class Converters {

    @TypeConverter
    public static String fromSapType(SapType type) {
        return type == null ? null : type.name();
    }

    @TypeConverter
    public static SapType toSapType(String value) {
        return value == null ? null : SapType.valueOf(value);
    }
}