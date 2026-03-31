package presentation;

import java.util.Scanner;

public class MainMenu {

    Scanner sc = new Scanner(System.in);

    public void start() {

        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";
        final String YELLOW = "\u001B[33m";

        while (true) {

            System.out.print(BLUE);
            System.out.println("┌──────────────────────────────────┐");
            System.out.println("│        CYBER CENTER SYSTEM       │");
            System.out.println("├──────────────────────────────────┤");
            System.out.print(RESET);

            System.out.print(BLUE + "│" + RESET);
            System.out.print(GREEN + " 1. Login                         ");
            System.out.println(BLUE + "│" + RESET);

            System.out.print(BLUE + "│" + RESET);
            System.out.print(GREEN + " 2. Register                      ");
            System.out.println(BLUE + "│" + RESET);

            System.out.print(BLUE + "│" + RESET);
            System.out.print(GREEN + " 0. Exit                          ");
            System.out.println(BLUE + "│" + RESET);

            System.out.print(BLUE);
            System.out.println("└──────────────────────────────────┘");
            System.out.print(RESET);

            System.out.print(YELLOW + "Choose: " + RESET);

            int choice = Integer.parseInt(this.sc.nextLine());

            switch (choice) {

                case 1:
                    new AuthMenu().login();
                    break;

                case 2:
                    new AuthMenu().register();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}