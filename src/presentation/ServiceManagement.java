package presentation;

import business.ServiceService;
import entity.Service;

import java.util.List;
import java.util.Scanner;

public class ServiceManagement {
    Scanner sc = new Scanner(System.in);
    ServiceService serviceService = new ServiceService();

    public void menu() {
        int choice;
        do {
            this.viewServiceManagementMenu();
            choice = this.sc.nextInt();

            switch (choice) {

                case 1:
                    this.viewServices();
                    break;

                case 2:
                    this.addService();
                    break;

                case 3:
                    this.updateService();
                    break;

                case 4:
                    this.deleteService();
                    break;

            }

        } while (choice != 5);
    }

    private void viewServiceManagementMenu() {
        final String BLUE = "\u001B[34m";
        final String YELLOW = "\u001B[33m";
        final String RESET = "\u001B[0m";

        String[] actions = {"View Services", "Add Service", "Update Service", "Delete Service", "Back"};
        final int width = 35;

        System.out.println(BLUE + "┌" + "─".repeat(width) + "┐" + RESET);
        final String title = "SERVICE MANAGEMENT";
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

    private void viewServices() {

        List<Service> list = this.serviceService.getAll();

        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";

        final int wId = 5;
        final int wName = 20;
        final int wPrice = 10;
        final int wStock = 10;
        final int wDesc = 30;

        System.out.print(BLUE);
        System.out.printf("┌%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┬%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┬%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┬%" + (-wStock) + "s", "─".repeat(wStock));
        System.out.printf("┬%" + (-wDesc) + "s┐\n", "─".repeat(wDesc));
        System.out.print(RESET);

        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wId + "s", "ID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wName + "s", "Name");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wPrice + "s", "Price");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wStock + "s", "Stock");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wDesc + "s", "Description");
        System.out.println(BLUE + "│" + RESET);

        System.out.print(BLUE);
        System.out.printf("├%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┼%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┼%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┼%" + (-wStock) + "s", "─".repeat(wStock));
        System.out.printf("┼%" + (-wDesc) + "s┤\n", "─".repeat(wDesc));
        System.out.print(RESET);

        for (Service s : list) {

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wId + "d", s.getServiceId());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wName + "s", s.getName());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wPrice + ".2f", s.getPrice());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wStock + "d", s.getStock());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wDesc + "s", s.getDescription());

            System.out.println(BLUE + "│" + RESET);
        }

        System.out.print(BLUE);
        System.out.printf("└%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┴%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┴%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┴%" + (-wStock) + "s", "─".repeat(wStock));
        System.out.printf("┴%" + (-wDesc) + "s┘\n", "─".repeat(wDesc));
        System.out.print(RESET);
    }

    private void addService() {

        this.sc.nextLine();

        System.out.print("Name: ");
        String name = this.sc.nextLine();

        System.out.print("Description: ");
        String desc = this.sc.nextLine();

        System.out.print("Price: ");
        double price = this.sc.nextDouble();

        System.out.print("Stock: ");
        int stock = this.sc.nextInt();

        Service s = new Service(0, name, desc, price, stock);

        this.serviceService.addService(s);

        System.out.println("Add service success!");
    }

    private void updateService() {

        List<Service> list = this.serviceService.getAll();
        if (list.isEmpty()) {
            System.out.println("No services to update!");
            return;
        }

        // Hiển thị bảng như viewServices()
        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";

        final int wId = 5;
        final int wName = 20;
        final int wPrice = 10;
        final int wStock = 10;
        final int wDesc = 30;

        // Header
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┬%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┬%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┬%" + (-wStock) + "s", "─".repeat(wStock));
        System.out.printf("┬%" + (-wDesc) + "s┐\n", "─".repeat(wDesc));
        System.out.print(RESET);

        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wId + "s", "ID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wName + "s", "Name");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wPrice + "s", "Price");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wStock + "s", "Stock");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wDesc + "s", "Description");
        System.out.println(BLUE + "│" + RESET);

        // Divider
        System.out.print(BLUE);
        System.out.printf("├%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┼%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┼%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┼%" + (-wStock) + "s", "─".repeat(wStock));
        System.out.printf("┼%" + (-wDesc) + "s┤\n", "─".repeat(wDesc));
        System.out.print(RESET);

        // Rows
        for (Service s : list) {
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wId + "d", s.getServiceId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wName + "s", s.getName());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wPrice + ".2f", s.getPrice());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wStock + "d", s.getStock());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wDesc + "s", s.getDescription());
            System.out.println(BLUE + "│" + RESET);
        }

        System.out.print(BLUE);
        System.out.printf("└%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┴%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┴%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┴%" + (-wStock) + "s", "─".repeat(wStock));
        System.out.printf("┴%" + (-wDesc) + "s┘\n", "─".repeat(wDesc));
        System.out.print(RESET);

        // Chọn service ID muốn update
        System.out.print("Enter Service ID to update: ");
        int id = this.sc.nextInt();

        if (!this.serviceService.exists(id)) {
            System.out.println("Service not found!");
            return;
        }

        Service s = this.serviceService.getById(id);
        this.sc.nextLine();
        
        while (true) {
            showUpdateMenuTable();
            int choice = this.sc.nextInt();
            this.sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("New Name: ");
                    s.setName(this.sc.nextLine());
                    break;
                case 2:
                    System.out.print("New Description: ");
                    s.setDescription(this.sc.nextLine());
                    break;
                case 3:
                    System.out.print("New Price: ");
                    s.setPrice(this.sc.nextDouble());
                    this.sc.nextLine();
                    break;
                case 4:
                    System.out.print("New Stock: ");
                    s.setStock(this.sc.nextInt());
                    this.sc.nextLine();
                    break;
                case 5:
                    this.serviceService.update(s);
                    System.out.println("Update success!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void deleteService() {

        System.out.print("Service ID: ");
        int id = this.sc.nextInt();

        if (!this.serviceService.exists(id)) {
            System.out.println("Service not found!");
            return;
        }

        this.sc.nextLine();

        System.out.print("Confirm delete (y/n): ");
        String confirm = this.sc.nextLine();

        if (confirm.equalsIgnoreCase("y")) {

            this.serviceService.delete(id);

            System.out.println("Delete success!");
        }
    }

    private void showUpdateMenuTable() {
        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";

        String[] fields = {"Name", "Description", "Price", "Stock", "Finish update"};
        int width = 25;

        System.out.print(BLUE + "┌" + "─".repeat(width) + "┐\n" + RESET);

        String title = "CHOOSE FIELD TO UPDATE";
        int padding = (width - title.length()) / 2;
        System.out.println(BLUE + "│" + RESET
                + " ".repeat(padding) + title + " ".repeat(width - padding - title.length())
                + BLUE + "│" + RESET);

        System.out.println(BLUE + "├" + "─".repeat(width) + "┤" + RESET);

        for (int i = 0; i < fields.length; i++) {
            String line = String.format("%d. %-20s", i + 1, fields[i]);
            System.out.println(BLUE + "│" + RESET + line + " ".repeat(width - line.length()) + BLUE + "│" + RESET);
        }

        System.out.println(BLUE + "└" + "─".repeat(width) + "┘" + RESET);
        System.out.print("\u001B[33m" + "Choice: " + RESET);
    }
}