package dao;

import model.Recipe;
import java.util.ArrayList;
import java.util.List;

public class RecipeDAO {
    private List<Recipe> recipes = new ArrayList<>();
    private int nextId = 1;

    public void addRecipe(String title, String ingredients) {
        recipes.add(new Recipe(nextId++, title, ingredients));
    }

    public List<Recipe> getAllRecipes() {
        return recipes;
    }

    public List<Recipe> searchByIngredient(String word) {
        List<Recipe> result = new ArrayList<>();
        for (Recipe r : recipes) {
            if (r.getIngredients().toLowerCase().contains(word.toLowerCase())) {
                result.add(r);
            }
        }
        return result;
    }
}
