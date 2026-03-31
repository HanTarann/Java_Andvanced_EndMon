package presentation;

import dao.UserDAO;
import entity.User;

import java.util.Scanner;

public class WalletMenu {

    Scanner sc = new Scanner(System.in);
    UserDAO userDAO = new UserDAO();

    public void menu(int userId) {
        User user = this.userDAO.loginById(userId);
        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        while (true) {
            viewWalletMenu();
            int choice = this.sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current balance: $" + user.getBalance());
                    break;

                case 2:
                    System.out.print("Enter top-up amount: ");
                    double amount = this.sc.nextDouble();
                    if (amount <= 0) {
                        System.out.println("Invalid amount!");
                    } else {
                        user.setBalance(user.getBalance() + amount);
                        if (this.userDAO.updateBalance(user)) {
                            System.out.println("Top-up successful! New balance: $" + user.getBalance());
                        } else {
                            System.out.println("Top-up failed!");
                        }
                    }
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private void viewWalletMenu() {
        final String BLUE = "\u001B[34m";
        final String YELLOW = "\u001B[33m";
        final String RESET = "\u001B[0m";

        String[] actions = {"View balance", "Top-up balance", "Back"};
        final int width = 35;

        // Header
        System.out.println(BLUE + "┌" + "─".repeat(width) + "┐" + RESET);
        String title = "WALLET MENU";
        int padding = (width - title.length()) / 2;
        System.out.println(BLUE + "│" + RESET
                + " ".repeat(padding) + title + " ".repeat(width - padding - title.length())
                + BLUE + "│" + RESET);
        System.out.println(BLUE + "├" + "─".repeat(width) + "┤" + RESET);

        // Items
        for (int i = 0; i < actions.length; i++) {
            String line = String.format("%d. %-30s", i + 1, actions[i]);
            System.out.println(BLUE + "│" + RESET + line + " ".repeat(width - line.length()) + BLUE + "│" + RESET);
        }

        // Footer
        System.out.println(BLUE + "└" + "─".repeat(width) + "┘" + RESET);
        System.out.print(YELLOW + "Choose: " + RESET);
    }

    // --- Hiển thị số dư và xác nhận logout ---
    public boolean confirmLogout(int userId, Scanner sc) {
        User user = this.userDAO.loginById(userId);
        if (user != null) {
            System.out.println("\nYour current balance: $" + user.getBalance());
            System.out.print("Are you sure you want to logout? (y/n): ");
            String confirm = sc.next();
            return confirm.equalsIgnoreCase("y");
        }
        return true; // nếu user không tồn tại thì vẫn logout
    }
}