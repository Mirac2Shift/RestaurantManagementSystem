package Kitchen;

import java.util.ArrayList;
import java.util.Scanner;

public class StockManager {
    private ArrayList<Ingredient> ingredients;

    public StockManager() {
        this.ingredients = new ArrayList<>();
        loadDefaultIngredients();
    }

    private void loadDefaultIngredients() {
        ingredients.add(new Ingredient("Mercimek", 50, 10, "kg"));
        ingredients.add(new Ingredient("Kirmizi Mercimek", 50, 10, "kg"));
        ingredients.add(new Ingredient("Zeytinyagi", 30, 5, "lt"));
        ingredients.add(new Ingredient("Bulgur", 30, 5, "kg"));
        ingredients.add(new Ingredient("Pirinc", 40, 10, "kg"));
        ingredients.add(new Ingredient("Yogurt", 35, 10, "kg"));
        ingredients.add(new Ingredient("Un", 40, 10, "kg"));
        ingredients.add(new Ingredient("Yumurta", 100, 20, "pcs"));
        ingredients.add(new Ingredient("Domates", 40, 10, "kg"));
        ingredients.add(new Ingredient("Yag", 40, 10, "lt"));

        ingredients.add(new Ingredient("Tavuk Gogsu", 40, 10, "kg"));
        ingredients.add(new Ingredient("Krema", 20, 5, "lt"));
        ingredients.add(new Ingredient("Makarna", 30, 5, "kg"));
        ingredients.add(new Ingredient("Et Doner", 30, 10, "kg"));
        ingredients.add(new Ingredient("Tereyagi", 20, 5, "kg"));
        ingredients.add(new Ingredient("Tavuk", 40, 10, "kg"));
        ingredients.add(new Ingredient("Biber", 25, 5, "kg"));
        ingredients.add(new Ingredient("Et", 40, 10, "kg"));
        ingredients.add(new Ingredient("Sogan", 50, 10, "kg"));
        ingredients.add(new Ingredient("Patates", 60, 15, "kg"));

        ingredients.add(new Ingredient("Kiyma", 30, 10, "kg"));
        ingredients.add(new Ingredient("Mantar", 20, 5, "kg"));
        ingredients.add(new Ingredient("Kasar Peyniri", 20, 5, "kg"));

        ingredients.add(new Ingredient("Sut", 50, 10, "lt"));
        ingredients.add(new Ingredient("Seker", 40, 10, "kg"));
        ingredients.add(new Ingredient("Kadayif", 20, 5, "kg"));
        ingredients.add(new Ingredient("Peynir", 20, 5, "kg"));
        ingredients.add(new Ingredient("Serbet", 25, 5, "lt"));
        ingredients.add(new Ingredient("Yufka", 30, 5, "kg"));
        ingredients.add(new Ingredient("Antep Fistigi", 15, 3, "kg"));

        ingredients.add(new Ingredient("Ayran", 100, 20, "pcs"));
        ingredients.add(new Ingredient("Kola", 100, 20, "pcs"));
        ingredients.add(new Ingredient("Limonata", 80, 15, "pcs"));
        ingredients.add(new Ingredient("Su", 200, 30, "pcs"));
    }

    public void addIngredient(String name, int quantity, int criticalLevel, String unit) {
        ingredients.add(new Ingredient(name, quantity, criticalLevel, unit));
    }

    public boolean orderFromSupplier(String name, int amount) {
        for (Ingredient ing : ingredients) {
            if (ing.getName().equalsIgnoreCase(name.trim())) {
                ing.addStock(amount);
                return true;
            }
        }
        return false;
    }

    public boolean useIngredient(String name, int amount) {
        for (Ingredient ing : ingredients) {
            if (ing.getName().equalsIgnoreCase(name.trim())) {
                return ing.useStock(amount);
            }
        }
        return false;
    }

    public ArrayList<Ingredient> getLowStockIngredients() {
        ArrayList<Ingredient> low = new ArrayList<>();
        for (Ingredient ing : ingredients) {
            if (ing.isLow()) {
                low.add(ing);
            }
        }
        return low;
    }

    public void listStock() {
        for (Ingredient ing : ingredients) {
            System.out.println(
                    ing.getName() + ": " + ing.getQuantity() + " " + ing.getUnit() + (ing.isLow() ? " [LOW]" : ""));
        }
    }

    public void openManagerStockMenu(Scanner scanner) {
        while (true) {
            System.out.println("1-List Stock  2-Order From Supplier  3-Show Low Stock  0-Back");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                continue;
            }

            if (choice == 0) {
                break;
            } else if (choice == 1) {
                listStock();
            } else if (choice == 2) {
                System.out.print("Ingredient name: ");
                String name = scanner.nextLine();
                System.out.print("Amount: ");
                try {
                    int amount = Integer.parseInt(scanner.nextLine().trim());
                    System.out.println(orderFromSupplier(name, amount) ? "Stock updated." : "Ingredient not found.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                }
            } else if (choice == 3) {
                ArrayList<Ingredient> low = getLowStockIngredients();
                if (low.isEmpty()) {
                    System.out.println("No low stock ingredients.");
                } else {
                    for (Ingredient ing : low) {
                        System.out.println(ing.getName() + ": " + ing.getQuantity() + " " + ing.getUnit());
                    }
                }
            }
        }
    }
}
