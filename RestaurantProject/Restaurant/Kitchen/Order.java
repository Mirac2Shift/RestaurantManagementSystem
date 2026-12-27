package Kitchen;
import java.util.ArrayList;

public class Order {
    private int orderId;
    private String tableId;
    private ArrayList<String> items;
    private String status;
    private String missingIngredientNote;

    public Order(int orderId, String tableId, ArrayList<String> items) {
        this.orderId = orderId;
        this.tableId = tableId;
        this.items = new ArrayList<>(items);
        this.status = "PENDING";
        this.missingIngredientNote = "";
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public void setMissingIngredientNote(String note) {
        this.missingIngredientNote = note;
    }
    public int getOrderId() { return orderId; }
    public String getTableId() { return tableId; }
    public ArrayList<String> getItems() { return items; }
    public String getStatus() { return status; }
    public String getMissingIngredientNote() { return missingIngredientNote; }
}
