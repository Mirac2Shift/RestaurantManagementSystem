import CodeGenerator.TimeManager;
import Kitchen.KitchenManager;
import Kitchen.StockManager;
import Menu.MenuDraft;
import Menu.MenuManager;
import Menu.Payment;
import TableRezervation.Reservation;
import TableRezervation.Table;
import TableRezervation.TableManager;
import User.Customer;
import User.HeadChef;
import User.Manager;
import User.Review;
import User.User;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Review> reviews = new ArrayList<>();
        ArrayList<Reservation> tableReservations = new ArrayList<>();

        TableManager tableManager = new TableManager();
        TimeManager timeManager = new TimeManager();
        StockManager stockManager = new StockManager();
        KitchenManager kitchenManager = new KitchenManager();

        ArrayList<User> users = new ArrayList<>();
        users.add(new Manager("Ahmet Yilmaz", "manager", "1234", reviews));
        users.add(new HeadChef("Mehmet Usta", "chef", "1234"));
        users.add(new Customer("Ali Kaya", "customer", "1234", reviews));

        while (true) {
            System.out.println("\n=== RESTAURANT MANAGEMENT SYSTEM ===");
            System.out.println("1. Login");
            System.out.println("2. Register as Customer");
            System.out.println("3. Time / Kiosk Menu (Check-in / Check-out)");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int choice = readInt(scanner);
            if (choice == 0) {
                System.out.println("Exiting...");
                break;
            } else if (choice == 1) {
                System.out.print("Username: ");
                String username = scanner.nextLine().trim();
                System.out.print("Password: ");
                String password = scanner.nextLine().trim();

                User loggedIn = findUser(users, username, password);
                if (loggedIn == null) {
                    System.out.println("Invalid username or password.");
                    continue;
                }

                if (loggedIn instanceof Manager) {
                    openManagerFlow(scanner, (Manager) loggedIn, stockManager);
                } else if (loggedIn instanceof HeadChef) {
                    openChefFlow(scanner, (HeadChef) loggedIn, kitchenManager);
                } else if (loggedIn instanceof Customer) {
                    openCustomerFlow(scanner, (Customer) loggedIn, tableManager, tableReservations, timeManager,
                            kitchenManager);
                }
            } else if (choice == 2) {
                System.out.print("Full Name: ");
                String fullName = scanner.nextLine().trim();
                System.out.print("Username: ");
                String username = scanner.nextLine().trim();
                System.out.print("Password: ");
                String password = scanner.nextLine().trim();

                users.add(new Customer(fullName, username, password, reviews));
                System.out.println("Customer account created. You can login now.");
            } else if (choice == 3) {
                timeManager.openMenu(scanner);
            } else {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    private static void openManagerFlow(Scanner scanner, Manager manager, StockManager stockManager) {
        while (true) {
            System.out.println("\n=== MANAGER PANEL (" + manager.getAdSoyad() + ") ===");
            System.out.println("1. Stock Tracking & Supplier Orders");
            System.out.println("2. View Customer Reviews");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            int choice = readInt(scanner);
            if (choice == 0) {
                break;
            } else if (choice == 1) {
                stockManager.openManagerStockMenu(scanner);
            } else if (choice == 2) {
                manager.degerlendirmeleriListele();
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void openChefFlow(Scanner scanner, HeadChef chef, KitchenManager kitchenManager) {
        while (true) {
            System.out.println("\n=== HEAD CHEF PANEL (" + chef.getAdSoyad() + ") ===");
            System.out.println("1. Kitchen Orders & Missing Ingredient Reports");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            int choice = readInt(scanner);
            if (choice == 0) {
                break;
            } else if (choice == 1) {
                kitchenManager.openChefMenu(scanner);
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void openCustomerFlow(
            Scanner scanner,
            Customer customer,
            TableManager tableManager,
            ArrayList<Reservation> tableReservations,
            TimeManager timeManager,
            KitchenManager kitchenManager) {
        while (true) {
            System.out.println("\n=== CUSTOMER PANEL (" + customer.getAdSoyad() + ") ===");
            System.out.println("1. Table Reservation & Food Order");
            System.out.println("2. Add Restaurant Review");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            int choice = readInt(scanner);
            if (choice == 0) {
                break;
            } else if (choice == 1) {
                String selectedTableId = tableManager.masaSecimEkrani(scanner, tableReservations);
                if (selectedTableId == null) {
                    continue;
                }

                System.out.print("Rezervasyonu onaylamak için tarihi tekrar girin (Örn: 27.12.2026): ");
                String date = scanner.nextLine().trim();
                System.out.print("Saati tekrar girin (Örn: 19:30): ");
                String timeStr = scanner.nextLine().trim();
                int startMinute = tableManager.saatiDakikayaCevir(timeStr);
                if (startMinute == -1) {
                    System.out.println("Invalid time format. Use HH:MM.");
                    continue;
                }

                Table selectedTable = findTableById(tableManager, selectedTableId);
                int tableCapacity = (selectedTable != null) ? selectedTable.getKapasite() : 2;
                int tableNo = (selectedTable != null) ? selectedTable.getGorunenNo() : 1;

                MenuManager menuManager = new MenuManager(tableCapacity, tableNo, timeStr);
                double totalAmount = menuManager.TakeOrder();

                System.out.print("Card Type (Credit/Debit): ");
                String cardType = scanner.nextLine().trim();
                System.out.print("Card Holder: ");
                String cardHolder = scanner.nextLine().trim();
                System.out.print("Card Number: ");
                String cardNumber = scanner.nextLine().trim();

                Payment payment = new Payment(cardType, cardHolder, cardNumber);
                if (payment.Pay(totalAmount)) {
                    timeManager.createReervation(
                            customer.getAdSoyad(),
                            selectedTableId,
                            date,
                            startMinute,
                            totalAmount,
                            tableReservations);

                    MenuDraft[] cart = menuManager.getCart();
                    int itemCount = menuManager.getCount();
                    if (itemCount > 0) {
                        ArrayList<String> orderItems = new ArrayList<>();
                        for (int i = 0; i < itemCount; i++) {
                            if (cart[i] != null) {
                                orderItems.add(cart[i].GetName());
                            }
                        }
                        kitchenManager.addOrder(selectedTableId, orderItems);
                        System.out.println("Order sent to kitchen.");
                    }
                }
            } else if (choice == 2) {
                customer.degerlendirmeEkle(scanner);
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static User findUser(ArrayList<User> users, String username, String password) {
        for (User u : users) {
            if (u.getKullaniciAdi().equals(username) && u.sifreDogrula(password)) {
                return u;
            }
        }
        return null;
    }

    private static Table findTableById(TableManager tableManager, String tableId) {
        for (Table t : tableManager.getMasalar()) {
            if (t.getId().equalsIgnoreCase(tableId)) {
                return t;
            }
        }
        return null;
    }

    private static int readInt(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
