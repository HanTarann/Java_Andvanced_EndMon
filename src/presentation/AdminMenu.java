package presentation;

import java.util.Scanner;

public class AdminMenu {

    Scanner sc = new Scanner(System.in);

    ServiceManagement serviceManagement = new ServiceManagement();
    PCManagement pcManagement = new PCManagement();

    public void menu() {

        int choice;

        do {

            viewAdminMenu();
            choice = this.sc.nextInt();

            switch (choice) {

                case 1:
                    serviceManagement.menu();
                    break;

                case 2:
                    pcManagement.menu();
                    break;

                case 3:
                    System.out.println("Logout...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }
    private void viewAdminMenu() {
        final String BLUE = "\u001B[34m";
        final String YELLOW = "\u001B[33m";
        final String RESET = "\u001B[0m";

        String[] actions = {"Manage Services", "Manage PCs", "Logout"};
        final int width = 35;

        System.out.println(BLUE + "┌" + "─".repeat(width) + "┐" + RESET);
        String title = "ADMIN MENU";
        int padding = (width - title.length()) / 2;
        System.out.println(BLUE + "│" + RESET
                + " ".repeat(padding) + title + " ".repeat(width - padding - title.length())
                + BLUE + "│" + RESET);
        System.out.println(BLUE + "├" + "─".repeat(width) + "┤" + RESET);

        for (int i = 0; i < actions.length; i++) {
            String line = String.format("%d. %-30s", i + 1, actions[i]);
            System.out.println(BLUE + "│" + RESET + line + " ".repeat(width - line.length()) + BLUE + "│" + RESET);
        }

        System.out.println(BLUE + "└" + "─".repeat(width) + "┘" + RESET);
        System.out.print(YELLOW + "Choose: " + RESET);
    }
}