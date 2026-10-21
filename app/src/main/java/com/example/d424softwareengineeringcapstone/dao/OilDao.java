package com.example.d424softwareengineeringcapstone.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;
import androidx.room.Update;

import com.example.d424softwareengineeringcapstone.entities.Oil;

import java.util.List;

@Dao
public interface OilDao {

    @Insert
    long insert(Oil oil);

    @Query("SELECT * FROM oils ORDER BY name ASC")
    List<Oil> getAllOils();

    @Query("SELECT * FROM oils WHERE id = :id")
    Oil getOilById(int id);

    @Update
    int update(Oil oil);

    @Delete
    int delete(Oil oil);
}
