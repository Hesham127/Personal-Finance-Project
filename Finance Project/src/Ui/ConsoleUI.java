package App;

import Domain.Category;
import Domain.Transaction;
import Domain.User;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final AppManager app;
    private final Scanner in = new Scanner(System.in);

    private Integer activeUserId = null;
    private boolean isAdmin = false;

    public ConsoleUI(AppManager app) {
        this.app = app;
    }

    public void run() {
        while (true) {
            if (activeUserId == null) {
                printGuestMenu();
                switch (readInt("Choose: ")) {
                    case 1 -> createUserFlow();      // retries on IllegalArgumentException
                    case 2 -> loginFlow();           // retries on IllegalArgumentException
                    case 0 -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> invalid();
                }
            } else if (isAdmin) {
                printAdminMenu();
                switch (readInt("Choose: ")) {
                    case 1 -> listAllUsersFlow();
                    case 2 -> listAllTransactionsFlow();
                    case 3 -> logout();
                    case 0 -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> invalid();
                }
            } else {
                printUserMenu();
                switch (readInt("Choose: ")) {
                    case 1 -> addTransactionFlow();  // retries on IllegalArgumentException
                    case 2 -> listMyTransactionsFlow();
                    case 3 -> myTotalFlow();
                    case 4 -> logout();
                    case 0 -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> invalid();
                }
            }
            System.out.println();
        }
    }

    // ---------------- Menus ----------------
    private void printGuestMenu() {
        System.out.println("=== Finance CLI (guest) ===");
        System.out.println("1) Create user");
        System.out.println("2) Login");
        System.out.println("0) Exit");
    }

    private void printUserMenu() {
        System.out.println("=== Finance CLI (user: " + activeUserId + ") ===");
        System.out.println("1) Add transaction");
        System.out.println("2) List my transactions");
        System.out.println("3) My total");
        System.out.println("4) Logout");
        System.out.println("0) Exit");
    }

    private void printAdminMenu() {
        System.out.println("=== Finance CLI (ADMIN) ===");
        System.out.println("1) List ALL users");
        System.out.println("2) List ALL transactions");
        System.out.println("3) Logout");
        System.out.println("0) Exit");
    }

    // ---------------- Guest flows (with retry) ----------------
    private void createUserFlow() {
        while (true) {
            try {
                String name = readLine("Name: ");
                String email = readLine("Email: ");
                String pass = readLine("Password: ");
                String phone = readLine("Phone (E.164, e.g. +201000000001): ");
                int id = app.createUser(name, email, pass, phone); // may throw IllegalArgumentException
                System.out.println("✅ User created with id = " + id);
                return; // success → exit flow
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
                if (!askRetry()) return; // user chose not to retry
            }
        }
    }

    private void loginFlow() {
        while (true) {
            try {
                String user = readLine("Username: ");
                String pass = readLine("Password: ");
                int id = app.login(user, pass); // may throw IllegalArgumentException
                activeUserId = id;
                isAdmin = user.equalsIgnoreCase("admin");
                System.out.println("✅ Login OK. Active user = " + id + (isAdmin ? " (admin)" : ""));
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
                if (!askRetry()) return;
            }
        }
    }

    // ---------------- User flows (with retry where needed) ----------------
    private void addTransactionFlow() {
        while (true) {
            try {
                double amount = readDouble("Amount (+income / -expense): ");
                String category = chooseCategory();  // now uses enum choice
                String desc = readLine("Description: ");
                app.addTransaction(activeUserId, amount, category, desc);
                System.out.println("✅ Transaction added.");
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("❌ " + e.getMessage());
                if (!askRetry()) return;
            }
        }
    }

    // helper to let user pick category from enum
    private String chooseCategory() {
        Category[] categories = Category.values();
        System.out.println("Available categories:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ") " + categories[i].name());
        }

        while (true) {
            int choice = readInt("Choose category number: ");
            if (choice >= 1 && choice <= categories.length) {
                return categories[choice - 1].name(); // return enum name as String
            }
            System.out.println("❌ Invalid choice, try again.");
        }
    }

    private void listMyTransactionsFlow() {
        printTransactionsForUser(activeUserId);
    }

    private void myTotalFlow() {
        double total = app.totalForUser(activeUserId);
        System.out.println("Σ Total = " + total);
    }

    // ---------------- Admin flows ----------------
    private void listAllUsersFlow() {
        List<User> users = app.listUsers();
        if (users.isEmpty()) {
            System.out.println("No users.");
            return;
        }
        for (User u : users) {
            System.out.println(u.getId() + " | " + u.getUserName() + " | " + u.getEmail() + " | " + u.getPhoneNumber());
        }
    }

    private void listAllTransactionsFlow() {
        List<User> users = app.listUsers();
        if (users.isEmpty()) {
            System.out.println("No users.");
            return;
        }
        for (User u : users) {
            System.out.println("User #" + u.getId() + " - " + u.getUserName());
            printTransactionsForUser(u.getId());
            System.out.println();
        }
    }

    // ---------------- Helpers ----------------
    private void printTransactionsForUser(int userId) {
        List<Transaction> list = app.listTransactionsForUser(userId);
        if (list.isEmpty()) {
            System.out.println("  (no transactions)");
            return;
        }
        for (Transaction t : list) {
            System.out.println("  #" + t.getId()
                    + "  amount=" + t.getAmount()
                    + "  category=" + t.getCategory()
                    + "  date=" + t.getDate()
                    + "  desc=" + t.getDescription());
        }
    }

    private void logout() {
        activeUserId = null;
        isAdmin = false;
        System.out.println("↩ Logged out.");
    }

    private void invalid() {
        System.out.println("Invalid choice");
    }

    // ---- Generic retry helper: asks user if they want to retry after an error ----
    private boolean askRetry() {
        String a = readLine("Try again? (y/n): ");
        return a.equalsIgnoreCase("y") || a.equalsIgnoreCase("yes");
    }

    // ---- Input helpers (also loop until valid number) ----
    private String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid integer.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }
    }
}
