package com.example.d424softwareengineeringcapstone.database;

import android.app.Application;

import com.example.d424softwareengineeringcapstone.dao.OilDao;
import com.example.d424softwareengineeringcapstone.dao.RecipeDao;
import com.example.d424softwareengineeringcapstone.dao.RecipeOilDao;
import com.example.d424softwareengineeringcapstone.dao.RecipeViewDao;
import com.example.d424softwareengineeringcapstone.dao.UserDao;
import com.example.d424softwareengineeringcapstone.entities.Oil;
import com.example.d424softwareengineeringcapstone.entities.Recipe;
import com.example.d424softwareengineeringcapstone.entities.RecipeOil;
import com.example.d424softwareengineeringcapstone.entities.RecipeView;
import com.example.d424softwareengineeringcapstone.entities.SapType;
import com.example.d424softwareengineeringcapstone.calculator.SapCalculator;
import com.example.d424softwareengineeringcapstone.calculator.NaohCalculator;
import com.example.d424softwareengineeringcapstone.calculator.KohCalculator;
import com.example.d424softwareengineeringcapstone.calculator.Koh90Calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Repository {

    private final AppDatabase database;
    private final OilDao oilDao;
    private final RecipeDao recipeDao;
    private final RecipeOilDao recipeOilDao;
    private final RecipeViewDao recipeViewDao;
    private final UserDao userDao;

    private static Repository INSTANCE;

    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    private Repository(Application application) {
        database = AppDatabase.getDatabase(application);
        oilDao = database.oilDao();
        recipeDao = database.recipeDao();
        recipeOilDao = database.recipeOilDao();
        recipeViewDao = database.recipeViewDao();
        userDao = database.userDao();
        seedDefaultOils();
    }

    private void seedDefaultOils() {
        if (!oilDao.getAllOils().isEmpty()) {
            return;
        }
        oilDao.insert(new Oil("Coconut Oil (76 deg)", 0.257, 0.183, 10, 258, 48, 19, 9, 3, 0, 8, 2, 0));
        oilDao.insert(new Oil("Olive Oil", 0.190, 0.135, 85, 105, 0, 0, 14, 3, 0, 69, 12, 1));
        oilDao.insert(new Oil("Palm Oil", 0.199, 0.142, 53, 145, 0, 1, 44, 5, 0, 39, 10, 0));
        oilDao.insert(new Oil("Castor Oil", 0.180, 0.128, 86, 95, 0, 0, 0, 0, 90, 4, 4, 0));
        oilDao.insert(new Oil("Shea Butter", 0.179, 0.128, 59, 116, 0, 0, 5, 40, 0, 48, 6, 0));
        oilDao.insert(new Oil("Sweet Almond Oil", 0.195, 0.139, 99, 97, 0, 0, 7, 0, 0, 71, 18, 0));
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

    public void insertRecipeOils(List<RecipeOil> recipeOils) {
        if (recipeOils != null && !recipeOils.isEmpty()) {
            recipeOilDao.insertAll(recipeOils);
        }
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
        double weightedHardness = 0;
        double weightedCleansing = 0;
        double weightedBubblyLather = 0;
        double weightedCreamyLather = 0;
        double weightedConditioning = 0;
        double weightedIodine = 0;
        double weightedIns = 0;
        double weightedLye = 0;

        StringBuilder oilTypesBuilder = new StringBuilder();

        SapType sapType = recipe.getSapType();

        for (int i = 0; i < recipeOils.size(); i++) {
            RecipeOil link = recipeOils.get(i);
            Oil oil = getOilById(link.getOilId());
            if (oil == null) {
                continue;
            }

            double pct = link.getPercentage() / 100.0;

            weightedHardness += (oil.getLauric() + oil.getMyristic() + oil.getPalmitic() + oil.getStearic()) * pct;
            weightedCleansing += (oil.getLauric() + oil.getMyristic()) * pct;
            weightedConditioning += (oil.getRicinoleic() + oil.getOleic() + oil.getLinoleic() + oil.getLinolenic()) * pct;
            weightedBubblyLather += (oil.getLauric() + oil.getMyristic() + oil.getRicinoleic()) * pct;
            weightedCreamyLather += (oil.getPalmitic() + oil.getStearic() + oil.getRicinoleic()) * pct;
            weightedIodine += oil.getIodineValue() * pct;
            weightedIns += oil.getIns() * pct;

            SapCalculator calc;
            if (sapType == SapType.KOH) {
                calc = new KohCalculator(oil.getLyeKoh());
            } else if (sapType == SapType.KOH_90) {
                calc = new Koh90Calculator(oil.getLyeKoh());
            } else {
                calc = new NaohCalculator(oil.getLyeNaoh());
            }
            weightedLye += calc.calculateLye(1.0, 0.0) * pct;

            if (i > 0) {
                oilTypesBuilder.append(", ");
            }
            oilTypesBuilder.append(oil.getName());
        }

        double superfatPct = recipe.getSuperfatValue() / 100.0;
        double totalLye = weightedLye * recipe.getOilAmountTotal() * (1.0 - superfatPct);

        return new RecipeView(
                recipe.getName(),
                recipe.getOilAmountTotal(),
                oilTypesBuilder.toString(),
                recipe.getSapType(),
                recipe.getSuperfatValue(),
                weightedHardness,
                weightedCleansing,
                weightedBubblyLather,
                weightedCreamyLather,
                weightedConditioning,
                weightedIodine,
                weightedIns,
                totalLye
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

    public void deleteRecipeOilsByRecipeId(int recipeId) {
        recipeOilDao.deleteRecipeOilsByRecipeId(recipeId);
    }

    public int deleteRecipeView(RecipeView recipeView) {
        return recipeViewDao.delete(recipeView);
    }

    public void deleteRecipeViewsByName(String name) {
        for (RecipeView rv : recipeViewDao.getAllRecipeViews()) {
            if (rv.getName() != null && rv.getName().equals(name)) {
                recipeViewDao.delete(rv);
            }
        }
    }

    public int deleteRecipeViewByName(String name) {
        return recipeViewDao.deleteByRecipeName(name);
    }

    public UserDao getUserDao() {
        return userDao;
    }
}