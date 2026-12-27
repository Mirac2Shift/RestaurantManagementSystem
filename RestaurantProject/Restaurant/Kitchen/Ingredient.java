package Kitchen;

public class Ingredient {
    private String name;
    private int quantity;
    private int criticalLevel;
    private String unit;

    public Ingredient(String name, int quantity, int criticalLevel, String unit){
        this.name = name;
        this.quantity = quantity;
        this.criticalLevel = criticalLevel;
        this.unit = unit;
    }
    public void addStock(int amount) {
        if (amount > 0) {
            this.quantity += amount;
        }
    }
    public boolean useStock(int amount) {
        if (amount > 0 && this.quantity >= amount) {
            this.quantity -= amount;
            return true;
        }
        return false;
    }
    public boolean isLow() {
        return this.quantity <= this.criticalLevel;
    }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public int getCriticalLevel() { return criticalLevel; }
    public String getUnit() { return unit; }
}
