package com.example.d424softwareengineeringcapstone.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.d424softwareengineeringcapstone.entities.User;

@Dao
public interface UserDao {
    @Insert
    long insert(User user);

    @Query("SELECT * FROM users WHERE username = :username")
    User getUserByUsername(String username);
}