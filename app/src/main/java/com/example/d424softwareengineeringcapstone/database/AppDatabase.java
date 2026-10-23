package com.example.d424softwareengineeringcapstone.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.d424softwareengineeringcapstone.entities.Oil;
import com.example.d424softwareengineeringcapstone.entities.Recipe;
import com.example.d424softwareengineeringcapstone.entities.RecipeOil;
import com.example.d424softwareengineeringcapstone.entities.RecipeView;
import com.example.d424softwareengineeringcapstone.entities.User;

import com.example.d424softwareengineeringcapstone.dao.OilDao;
import com.example.d424softwareengineeringcapstone.dao.RecipeDao;
import com.example.d424softwareengineeringcapstone.dao.RecipeOilDao;
import com.example.d424softwareengineeringcapstone.dao.RecipeViewDao;
import com.example.d424softwareengineeringcapstone.dao.UserDao;


@Database(entities = {Oil.class, Recipe.class, RecipeOil.class, RecipeView.class, User.class}, version = 6, exportSchema = false)
@TypeConverters(Converters.class)
public abstract class AppDatabase extends RoomDatabase {

    private static final String DATABASE_NAME = "soap_calculator.db";
    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            DATABASE_NAME)
                            .allowMainThreadQueries()
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    public abstract OilDao oilDao();

    public abstract RecipeDao recipeDao();

    public abstract RecipeOilDao recipeOilDao();

    public abstract RecipeViewDao recipeViewDao();

    public abstract UserDao userDao();
}
