package presentation;

import java.util.Scanner;

public class CustomerMenu {

    private final Scanner sc = new Scanner(System.in);
    private final BookPC bookPC = new BookPC();
    private final OrderFood orderFood = new OrderFood();
    private final WalletMenu walletMenu = new WalletMenu();

    private int currentBookingId = -1; // lưu booking hiện tại

    public void menu(int userId) {

        while (true) {

            this.viewCustomerMenu();
            System.out.print("Choose: ");
            int choice = this.sc.nextInt();

            switch (choice) {

                case 1:
                    this.walletMenu.menu(userId); // menu nạp tiền riêng
                    break;

                case 2:
                    int bookingId = this.bookPC.menu(userId);
                    if (bookingId != -1) {
                        this.currentBookingId = bookingId;
                    }
                    break;

                case 3:
                    if (this.currentBookingId == -1) {
                        System.out.println("You must book a PC first!");
                    } else {
                        this.orderFood.menu(userId, this.currentBookingId);
                    }
                    break;

                case 4:
                    // Nếu có session, finish luôn
                    if (this.currentBookingId != -1) {
                        this.bookPC.checkout(this.currentBookingId); // checkout + finishSession
                        this.currentBookingId = -1;
                    }

                    // Hiển thị số dư và hỏi logout
                    boolean confirm = this.walletMenu.confirmLogout(userId, this.sc);
                    if (confirm) {
                        System.out.println("Logged out successfully!");
                        return;
                    }
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private void viewCustomerMenu() {
        final String BLUE = "\u001B[34m";
        final String RESET = "\u001B[0m";

        String[] actions = {
                "Top-up / Wallet",
                "Book PC",
                "Order Food",
                "Logout"
        };

        final int width = 35; // chiều rộng box

        // Header
        System.out.println(BLUE + "┌" + "─".repeat(width) + "┐" + RESET);
        final String title = "CUSTOMER MENU";
        int padding = (width - title.length()) / 2;
        System.out.println(BLUE + "│" + RESET
                + " ".repeat(padding) + title + " ".repeat(width - padding - title.length())
                + BLUE + "│" + RESET);
        System.out.println(BLUE + "├" + "─".repeat(width) + "┤" + RESET);

        // Menu items
        for (int i = 0; i < actions.length; i++) {
            String line = String.format("%d. %-30s", i + 1, actions[i]);
            System.out.println(BLUE + "│" + RESET + line + " ".repeat(width - line.length()) + BLUE + "│" + RESET);
        }

        // Footer
        System.out.println(BLUE + "└" + "─".repeat(width) + "┘" + RESET);
    }
}