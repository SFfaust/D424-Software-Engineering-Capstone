package com.example.d424softwareengineeringcapstone.database;

import android.app.Application;

import com.example.d424softwareengineeringcapstone.dao.OilDao;
import com.example.d424softwareengineeringcapstone.dao.RecipeDao;
import com.example.d424softwareengineeringcapstone.dao.RecipeOilDao;
import com.example.d424softwareengineeringcapstone.dao.RecipeViewDao;
import com.example.d424softwareengineeringcapstone.entities.Oil;
import com.example.d424softwareengineeringcapstone.entities.Recipe;
import com.example.d424softwareengineeringcapstone.entities.RecipeOil;
import com.example.d424softwareengineeringcapstone.entities.RecipeView;
import com.example.d424softwareengineeringcapstone.entities.SapType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class Repository {

    private final OilDao oilDao;
    private final RecipeDao recipeDao;
    private final RecipeOilDao recipeOilDao;
    private final RecipeViewDao recipeViewDao;

    private static Repository INSTANCE;

    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    private Repository(Application application) {
        AppDatabase database = AppDatabase.getDatabase(application);
        oilDao = database.oilDao();
        recipeDao = database.recipeDao();
        recipeOilDao = database.recipeOilDao();
        recipeViewDao = database.recipeViewDao();
    }

    public static Repository getInstance(Application application) {
        if (INSTANCE == null) {
            synchronized (Repository.class) {
                if (INSTANCE == null) {
                    INSTANCE = new Repository(application);
                }
            }
        }
        return INSTANCE;
    }


    public long insertOil(Oil oil) {
        return oilDao.insert(oil);
    }

    public List<Oil> getAllOils() {
        return oilDao.getAllOils();
    }

    public Oil getOilById(int id) {
        return oilDao.getOilById(id);
    }

    public int updateOil(Oil oil) {
        return oilDao.update(oil);
    }

    public int deleteOil(Oil oil) {
        return oilDao.delete(oil);
    }


    public long insertRecipeWithOils(Recipe recipe, List<RecipeOil> recipeOils) {
        long recipeId = recipeDao.insert(recipe);
        for (RecipeOil ro : recipeOils) {
            ro.setRecipeId((int) recipeId);
        }
        if (!recipeOils.isEmpty()) {
            recipeOilDao.insertAll(recipeOils);
        }
        return recipeId;
    }

    public List<Recipe> getAllRecipes() {
        return recipeDao.getAllRecipes();
    }

    public Recipe getRecipeById(int id) {
        return recipeDao.getRecipeById(id);
    }

    public int updateRecipe(Recipe recipe) {
        return recipeDao.update(recipe);
    }

    public int deleteRecipe(Recipe recipe) {
        return recipeDao.delete(recipe);
    }

    public List<RecipeOil> getRecipeOilsByRecipeId(int recipeId) {
        return recipeOilDao.getRecipeOilsByRecipeId(recipeId);
    }


    public List<Oil> getOilsForRecipe(int recipeId) {
        List<RecipeOil> links = getRecipeOilsByRecipeId(recipeId);
        List<Oil> oils = new ArrayList<>();
        for (RecipeOil link : links) {
            Oil oil = getOilById(link.getOilId());
            if (oil != null) {
                oils.add(oil);
            }
        }
        return oils;
    }


    public RecipeView calculateRecipeView(Recipe recipe, List<RecipeOil> recipeOils) {
        double hardness = 0;
        double cleansing = 0;
        double bubblyLather = 0;
        double creamyLather = 0;
        double conditioning = 0;
        double iodine = 0;
        double ins = 0;
        double lye = 0;

        StringBuilder oilTypesBuilder = new StringBuilder();

        for (int i = 0; i < recipeOils.size(); i++) {
            RecipeOil link = recipeOils.get(i);
            Oil oil = getOilById(link.getOilId());
            if (oil == null) {
                continue;
            }

            double pct = link.getPercentage() / 100.0;

            hardness += (oil.getLauric() + oil.getMyristic() + oil.getPalmitic() + oil.getStearic()) * pct;

            cleansing += (oil.getLauric() + oil.getMyristic()) * pct;

            bubblyLather += (oil.getLauric() + oil.getMyristic() + oil.getRicinoleic()) * pct;

            creamyLather += (oil.getRicinoleic() + oil.getLauric() + oil.getMyristic()) * pct;

            conditioning += (oil.getOleic() + oil.getLinoleic() + oil.getLinolenic()) * pct;

            iodine += oil.getIodineValue() * pct;

            ins += oil.getIns() * pct;

            lye += (recipe.getSapType() == SapType.KOH ? oil.getLyeKoh() : oil.getLyeNaoh()) * pct;

            if (i > 0) {
                oilTypesBuilder.append(", ");
            }
            oilTypesBuilder.append(oil.getName());
        }

        double superfatPct = recipe.getSuperfatValue() / 100.0;
        lye = lye * (1.0 - superfatPct);

        return new RecipeView(
                recipe.getName(),
                recipe.getOilAmountTotal(),
                oilTypesBuilder.toString(),
                recipe.getSapType(),
                recipe.getSuperfatValue(),
                hardness,
                cleansing,
                bubblyLather,
                creamyLather,
                conditioning,
                iodine,
                ins,
                lye
        );
    }

    public long insertRecipeView(RecipeView recipeView) {
        return recipeViewDao.insert(recipeView);
    }

    public List<RecipeView> getAllRecipeViews() {
        return recipeViewDao.getAllRecipeViews();
    }

    public RecipeView getRecipeViewById(int id) {
        return recipeViewDao.getRecipeViewById(id);
    }

    public int updateRecipeView(RecipeView recipeView) {
        return recipeViewDao.update(recipeView);
    }

    public int deleteRecipeView(RecipeView recipeView) {
        return recipeViewDao.delete(recipeView);
    }
}
