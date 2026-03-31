package presentation;

import business.PCService;
import entity.PC;

import java.util.List;
import java.util.Scanner;

public class PCManagement {

    Scanner sc = new Scanner(System.in);
    PCService pcService = new PCService();

    public void menu() {

        int choice;

        do {

            this.viewPCManagementMenu();

            choice = this.sc.nextInt();

            switch (choice) {

                case 1:
                    this.viewPCs();
                    break;

                case 2:
                    this.addPC();
                    break;

                case 3:
                    this.updatePC();
                    break;

                case 4:
                    this.deletePC();
                    break;
            }

        } while (choice != 5);
    }

    private void viewPCManagementMenu() {
        final String BLUE = "\u001B[34m";
        final String YELLOW = "\u001B[33m";
        final String RESET = "\u001B[0m";

        String[] actions = {"View PCs", "Add PC", "Update PC", "Delete PC", "Back"};
        final int width = 35;

        System.out.println(BLUE + "┌" + "─".repeat(width) + "┐" + RESET);
        final String title = "PC MANAGEMENT";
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

    private void viewPCs() {

        List<PC> list = this.pcService.getAll();

        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";

        final int wId = 5;
        final int wName = 10;
        final int wZone = 6;
        final int wConfig = 35;
        final int wPrice = 10;
        final int wStatus = 12;

        System.out.print(BLUE);
        System.out.printf("┌%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┬%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┬%" + (-wZone) + "s", "─".repeat(wZone));
        System.out.printf("┬%" + (-wConfig) + "s", "─".repeat(wConfig));
        System.out.printf("┬%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┬%" + (-wStatus) + "s┐\n", "─".repeat(wStatus));
        System.out.print(RESET);

        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wId + "s", "ID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wName + "s", "PC");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wZone + "s", "Zone");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wConfig + "s", "Configuration");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wPrice + "s", "Price");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wStatus + "s", "Status");
        System.out.println(BLUE + "│" + RESET);

        System.out.print(BLUE);
        System.out.printf("├%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┼%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┼%" + (-wZone) + "s", "─".repeat(wZone));
        System.out.printf("┼%" + (-wConfig) + "s", "─".repeat(wConfig));
        System.out.printf("┼%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┼%" + (-wStatus) + "s┤\n", "─".repeat(wStatus));
        System.out.print(RESET);

        for (PC pc : list) {

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wId + "d", pc.getPcId());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wName + "s", pc.getPcNumber());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wZone + "d", pc.getZoneId());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wConfig + "s", pc.getConfiguration());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wPrice + ".0f", pc.getPricePerHour());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wStatus + "s", pc.getStatus());

            System.out.println(BLUE + "│" + RESET);
        }

        System.out.print(BLUE);
        System.out.printf("└%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┴%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┴%" + (-wZone) + "s", "─".repeat(wZone));
        System.out.printf("┴%" + (-wConfig) + "s", "─".repeat(wConfig));
        System.out.printf("┴%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┴%" + (-wStatus) + "s┘\n", "─".repeat(wStatus));
        System.out.print(RESET);
    }

    private void addPC() {

        this.sc.nextLine();

        System.out.print("PC Number: ");
        String number = this.sc.nextLine();

        System.out.print("Zone ID: ");
        int zone = this.sc.nextInt();

        this.sc.nextLine();

        System.out.print("Configuration: ");
        String config = this.sc.nextLine();

        System.out.print("Price per hour: ");
        double price = this.sc.nextDouble();

        this.sc.nextLine();

        System.out.print("Status: ");
        String status = this.sc.nextLine();

        PC pc = new PC(0, number, zone, config, price, status);

        this.pcService.add(pc);

        System.out.println("Add PC success!");
    }

    private void updatePC() {

        List<PC> list = this.pcService.getAll();
        if (list.isEmpty()) {
            System.out.println("No PCs to update!");
            return;
        }

        // Hiển thị bảng PC như viewPCs()
        this.viewPCs();

        System.out.print("Enter PC ID to update: ");
        int id = this.sc.nextInt();

        if (!this.pcService.exists(id)) {
            System.out.println("PC not found!");
            return;
        }

        PC pc = this.pcService.getById(id);
        this.sc.nextLine(); // consume newline

        while (true) {
            // Hiển thị menu bảng chọn trường muốn update
            this.showPCUpdateMenuTable();

            int choice = this.sc.nextInt();
            this.sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("New PC Number: ");
                    pc.setPcNumber(this.sc.nextLine());
                    break;
                case 2:
                    System.out.print("New Zone ID: ");
                    pc.setZoneId(this.sc.nextInt());
                    this.sc.nextLine();
                    break;
                case 3:
                    System.out.print("New Configuration: ");
                    pc.setConfiguration(this.sc.nextLine());
                    break;
                case 4:
                    System.out.print("New Price per hour: ");
                    pc.setPricePerHour(this.sc.nextDouble());
                    this.sc.nextLine();
                    break;
                case 5:
                    System.out.print("New Status: ");
                    pc.setStatus(this.sc.nextLine());
                    break;
                case 6:
                    this.pcService.update(pc);
                    System.out.println("Update success!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    private void showPCUpdateMenuTable() {
        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";

        String[] fields = {"PC Number", "Zone ID", "Configuration", "Price per hour", "Status", "Finish update"};
        final int width = 30;

        System.out.print(BLUE + "┌" + "─".repeat(width) + "┐\n" + RESET);

        final String title = "CHOOSE FIELD TO UPDATE";
        int padding = (width - title.length()) / 2;
        System.out.println(BLUE + "│" + RESET
                + " ".repeat(padding) + title + " ".repeat(width - padding - title.length())
                + BLUE + "│" + RESET);

        System.out.println(BLUE + "├" + "─".repeat(width) + "┤" + RESET);

        for (int i = 0; i < fields.length; i++) {
            String line = String.format("%d. %-25s", i + 1, fields[i]);
            System.out.println(BLUE + "│" + RESET + line + " ".repeat(width - line.length()) + BLUE + "│" + RESET);
        }

        System.out.println(BLUE + "└" + "─".repeat(width) + "┘" + RESET);
        System.out.print("\u001B[33m" + "Choice: " + RESET);
    }

    private void deletePC() {

        System.out.print("PC ID: ");
        int id = this.sc.nextInt();

        if (!this.pcService.exists(id)) {
            System.out.println("PC not found!");
            return;
        }

        this.sc.nextLine();

        System.out.print("Confirm delete (y/n): ");
        String confirm = this.sc.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            this.pcService.delete(id);
            System.out.println("Delete success!");
        }
    }
}