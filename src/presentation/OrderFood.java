package presentation;

import business.OrderService;
import business.PaymentService;
import business.ServiceService;
import entity.Service;

import java.util.List;
import java.util.Scanner;

public class OrderFood {

    Scanner sc = new Scanner(System.in);
    ServiceService serviceService = new ServiceService();
    OrderService orderService = new OrderService();
    PaymentService paymentService = new PaymentService();

    public void menu(int userId, int bookingId) {
        while (true) {
            this.viewOrderFoodMenu();
            int choice = this.sc.nextInt();

            switch (choice) {
                case 1:
                    this.viewMenu();
                    break;
                case 2:
                    this.orderFood(userId, bookingId);
                    break;
                case 3:
                    this.viewMyOrders(userId, bookingId); // <-- mới
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private void viewOrderFoodMenu() {
        final String BLUE = "\u001B[34m";
        final String YELLOW = "\u001B[33m";
        final String RESET = "\u001B[0m";

        String[] actions = {"View menu", "Order food", "View My Orders", "Back"};
        final int width = 35;

        System.out.println(BLUE + "┌" + "─".repeat(width) + "┐" + RESET);
        final String title = "ORDER FOOD";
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

    private void viewMenu() {
        List<Service> list = this.serviceService.getAllCustomer();

        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";

        final int wId = 5;
        final int wName = 25;
        final int wPrice = 10;

        // Header viền trên
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┬%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┬%" + (-wPrice) + "s┐\n", "─".repeat(wPrice));
        System.out.print(RESET);

        // Header tên cột
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wId + "s", "ID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wName + "s", "Service");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wPrice + "s", "Price");
        System.out.println(BLUE + "│" + RESET);

        // Header viền dưới
        System.out.print(BLUE);
        System.out.printf("├%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┼%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┼%" + (-wPrice) + "s┤\n", "─".repeat(wPrice));
        System.out.print(RESET);

        // Dữ liệu
        for (Service s : list) {
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wId + "d", s.getServiceId());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wName + "s", s.getName());

            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wPrice + ".0f", s.getPrice());

            System.out.println(BLUE + "│" + RESET);
        }

        // Footer
        System.out.print(BLUE);
        System.out.printf("└%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┴%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┴%" + (-wPrice) + "s┘\n", "─".repeat(wPrice));
        System.out.print(RESET);
    }

    private void orderFood(int userId, int bookingId) {
        System.out.print("Enter Service ID: ");
        int serviceId = this.sc.nextInt();

        System.out.print("Enter quantity: ");
        int qty = this.sc.nextInt();

        Service service = this.serviceService.getById(serviceId);
        double totalPrice = service.getPrice() * qty;

        // Check balance & pay
        boolean paid = this.paymentService.pay(userId, totalPrice, "ORDER_FOOD", "Order food " + service.getName());
        if (!paid) {
            System.out.println("Not enough balance! Needed: " + totalPrice);
            return;
        }

        boolean result = this.orderService.orderFood(bookingId, userId, serviceId, qty);

        if (result) {
            System.out.println("Order success!");
        } else {
            System.out.println("Order failed!");
        }
    }

    private void viewMyOrders(int userId, int bookingId) {
        List<entity.Order> orders = this.orderService.getOrdersByBookingId(bookingId);

        if (orders.isEmpty()) {
            System.out.println("You have no orders for this booking.");
            return;
        }

        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";

        final int wId = 8;
        final int wName = 25;
        final int wQty = 6;
        final int wTotal = 10;
        final int wStatus = 12;

        // Header
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┬%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┬%" + (-wQty) + "s", "─".repeat(wQty));
        System.out.printf("┬%" + (-wTotal) + "s", "─".repeat(wTotal));
        System.out.printf("┬%" + (-wStatus) + "s┐\n", "─".repeat(wStatus));
        System.out.print(RESET);

        // Column titles
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wId + "s", "Order ID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wName + "s", "Service");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wQty + "s", "Qty");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wTotal + "s", "Total");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wStatus + "s", "Status");
        System.out.println(BLUE + "│" + RESET);

        // Divider
        System.out.print(BLUE);
        System.out.printf("├%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┼%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┼%" + (-wQty) + "s", "─".repeat(wQty));
        System.out.printf("┼%" + (-wTotal) + "s", "─".repeat(wTotal));
        System.out.printf("┼%" + (-wStatus) + "s┤\n", "─".repeat(wStatus));
        System.out.print(RESET);

        // Rows
        for (entity.Order o : orders) {
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wId + "d", o.getOrderId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wName + "s", o.getServiceName());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wQty + "d", o.getQuantity());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wTotal + ".0f", o.getTotalAmount());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wStatus + "s", o.getStatus());
            System.out.println(BLUE + "│" + RESET);
        }

        // Footer
        System.out.print(BLUE);
        System.out.printf("└%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┴%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┴%" + (-wQty) + "s", "─".repeat(wQty));
        System.out.printf("┴%" + (-wTotal) + "s", "─".repeat(wTotal));
        System.out.printf("┴%" + (-wStatus) + "s┘\n", "─".repeat(wStatus));
        System.out.print(RESET);
    }
}