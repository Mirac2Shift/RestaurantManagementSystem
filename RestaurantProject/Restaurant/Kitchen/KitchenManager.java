package Kitchen;

import java.util.ArrayList;
import java.util.Scanner;

public class KitchenManager {
    private ArrayList<Order> orderQueue;
    private int nextOrderId;

    public KitchenManager() {
        this.orderQueue = new ArrayList<>();
        this.nextOrderId = 1;
    }

    public Order addOrder(String tableId, ArrayList<String> items) {
        Order order = new Order(nextOrderId++, tableId, items);
        orderQueue.add(order);
        return order;
    }

    public boolean updateOrderStatus(int orderId, String newStatus) {
        for (Order o : orderQueue) {
            if (o.getOrderId() == orderId) {
                o.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }

    public boolean reportMissingIngredient(int orderId, String note) {
        for (Order o : orderQueue) {
            if (o.getOrderId() == orderId) {
                o.setMissingIngredientNote(note);
                return true;
            }
        }
        return false;
    }

    public void listOrders() {
        if (orderQueue.isEmpty()) {
            System.out.println("No orders in queue.");
            return;
        }
        for (Order o : orderQueue) {
            System.out.println(
                    "Order #" + o.getOrderId() +
                            " | Table: " + o.getTableId() +
                            " | Status: " + o.getStatus() +
                            " | Items: " + o.getItems() +
                            (o.getMissingIngredientNote().isEmpty() ? ""
                                    : " | Missing: " + o.getMissingIngredientNote()));
        }
    }

    public void openChefMenu(Scanner scanner) {
        while (true) {
            System.out.println("1-List Orders  2-Update Status  3-Report Missing Ingredient  0-Back");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                continue;
            }

            if (choice == 0) {
                break;
            } else if (choice == 1) {
                listOrders();
            } else if (choice == 2) {
                System.out.print("Order ID: ");
                try {
                    int id = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("New status (PENDING/PREPARING/READY/SERVED): ");
                    String status = scanner.nextLine().trim().toUpperCase();
                    System.out.println(updateOrderStatus(id, status) ? "Updated." : "Order not found.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                }
            } else if (choice == 3) {
                System.out.print("Order ID: ");
                try {
                    int id = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Missing ingredient: ");
                    String note = scanner.nextLine().trim();
                    System.out.println(reportMissingIngredient(id, note) ? "Reported." : "Order not found.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number.");
                }
            }
        }
    }
}
