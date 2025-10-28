import dao.RecipeDAO;
import dao.RatingDAO;
import model.Recipe;
import java.util.List;
import java.util.Scanner;

public class SpiceBookApp {
    public static void main(String[] args) {
        RecipeDAO recipeDAO = new RecipeDAO();
        RatingDAO ratingDAO = new RatingDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== SPICEBOOK MENU ===");
            System.out.println("1. Add Recipe");
            System.out.println("2. View All Recipes");
            System.out.println("3. Search Recipe");
            System.out.println("4. Rate Recipe");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter recipe title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter ingredients: ");
                    String ing = sc.nextLine();
                    recipeDAO.addRecipe(title, ing);
                    System.out.println("Recipe added!");
                }

                case 2 -> {
                    List<Recipe> all = recipeDAO.getAllRecipes();
                    if (all.isEmpty()) System.out.println("No recipes yet.");
                    else all.forEach(System.out::println);
                }

                case 3 -> {
                    System.out.print("Enter ingredient to search: ");
                    String word = sc.nextLine();
                    List<Recipe> found = recipeDAO.searchByIngredient(word);
                    if (found.isEmpty()) System.out.println("No recipe found!");
                    else found.forEach(System.out::println);
                }

                case 4 -> {
                    System.out.print("Enter recipe ID to rate: ");
                    int id = sc.nextInt();
                    System.out.print("Enter rating (1–5): ");
                    int rate = sc.nextInt();
                    ratingDAO.addRating(id, rate);
                    System.out.println("Rating added!");
                }

                case 5 -> System.out.println("Goodbye!");

                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}
