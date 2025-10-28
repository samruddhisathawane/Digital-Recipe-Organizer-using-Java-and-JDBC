package dao;

import java.util.HashMap;
import java.util.Map;

public class RatingDAO {
    private Map<Integer, Integer> ratings = new HashMap<>();

    public void addRating(int recipeId, int rating) {
        ratings.put(recipeId, rating);
    }

    public int getRating(int recipeId) {
        return ratings.getOrDefault(recipeId, 0);
    }
}
