package presentation;

import business.BookingService;
import business.PCService;
import business.PaymentService;
import entity.Booking;
import entity.Order;
import entity.PC;

import java.util.List;
import java.util.Scanner;

public class BookPC {

    private final PCService pcService = new PCService();
    private final BookingService bookingService = new BookingService();
    private final PaymentService paymentService = new PaymentService();
    private final Scanner sc = new Scanner(System.in);

    // Hiển thị danh sách PC trống


    public int menu(int userId) {
        while (true) {
            this.viewBookPCMenu();
            int choice = this.sc.nextInt();

            switch (choice) {
                case 1:
                    this.viewAvailablePCsTable();
                    break;

                case 2:
                    int bookingId = this.bookPC(userId);
                    return bookingId;
                case 0:
                    return -1;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void viewBookPCMenu() {
        final String BLUE = "\u001B[34m";
        final String YELLOW = "\u001B[33m";
        final String RESET = "\u001B[0m";

        String[] actions = {"View available PCs", "Book PC", "Back"};
        final int width = 40;

        System.out.println(BLUE + "┌" + "─".repeat(width) + "┐" + RESET);
        final String title = "BOOK PC";
        int padding = (width - title.length()) / 2;
        System.out.println(BLUE + "│" + RESET
                + " ".repeat(padding) + title + " ".repeat(width - padding - title.length())
                + BLUE + "│" + RESET);
        System.out.println(BLUE + "├" + "─".repeat(width) + "┤" + RESET);

        for (int i = 0; i < actions.length; i++) {
            String line = String.format("%d. %-35s", i + 1, actions[i]);
            System.out.println(BLUE + "│" + RESET + line + " ".repeat(width - line.length()) + BLUE + "│" + RESET);
        }

        System.out.println(BLUE + "└" + "─".repeat(width) + "┘" + RESET);
        System.out.print(YELLOW + "Choose: " + RESET);
    }


    private void viewAvailablePCsTable() {
        List<PC> list = this.pcService.getAvailablePC(); // chỉ lấy PC trống

        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";

        final int wId = 5;
        final int wName = 10;
        final int wZone = 6;
        final int wConfig = 35;
        final int wPrice = 10;
        final int wStatus = 12;

        // Header viền trên
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┬%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┬%" + (-wZone) + "s", "─".repeat(wZone));
        System.out.printf("┬%" + (-wConfig) + "s", "─".repeat(wConfig));
        System.out.printf("┬%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┬%" + (-wStatus) + "s┐\n", "─".repeat(wStatus));
        System.out.print(RESET);

        // Header tên cột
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

        // Header viền dưới
        System.out.print(BLUE);
        System.out.printf("├%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┼%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┼%" + (-wZone) + "s", "─".repeat(wZone));
        System.out.printf("┼%" + (-wConfig) + "s", "─".repeat(wConfig));
        System.out.printf("┼%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┼%" + (-wStatus) + "s┤\n", "─".repeat(wStatus));
        System.out.print(RESET);

        // Dữ liệu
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

        // Footer
        System.out.print(BLUE);
        System.out.printf("└%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┴%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┴%" + (-wZone) + "s", "─".repeat(wZone));
        System.out.printf("┴%" + (-wConfig) + "s", "─".repeat(wConfig));
        System.out.printf("┴%" + (-wPrice) + "s", "─".repeat(wPrice));
        System.out.printf("┴%" + (-wStatus) + "s┘\n", "─".repeat(wStatus));
        System.out.print(RESET);
    }

    private int bookPC(int userId) {
        System.out.print("Enter PC ID to book: ");
        int pcId = this.sc.nextInt();

        PC pc = this.pcService.getById(pcId);
        if (pc == null || !pc.getStatus().equals("AVAILABLE")) {
            System.out.println("Error: This PC is already booked!");
            return -1;
        }

        System.out.print("Enter hours to play: ");
        int hours = this.sc.nextInt();
        double totalFee = hours * pc.getPricePerHour();

        // Check balance and pay
        boolean canPay = this.paymentService.pay(userId, totalFee, "BOOK_PC", "Booking PC " + pc.getPcNumber());
        if (!canPay) {
            System.out.println("Not enough balance! Needed: " + totalFee);
            return -1;
        }

        int bookingId = this.bookingService.bookPC(userId, pcId, hours);
        if (bookingId != -1) {
            System.out.println("Book PC success!");
            System.out.println("Estimated time: " + hours + " hours");
        } else {
            System.out.println("Booking failed!");
        }

        return bookingId;
    }

    public void checkout(int bookingId) {
        Booking booking = this.bookingService.getBookingById(bookingId);
        if (booking == null) {
            System.out.println("Error: Booking not found!");
            return;
        }

        PC pc = this.pcService.getById(booking.getPcId());
        double pcFee = booking.getHours() * pc.getPricePerHour();
        List<Order> orders = this.bookingService.getOrdersByBookingId(bookingId);
        double foodFee = orders.stream().mapToDouble(Order::getTotalAmount).sum();
        double total = pcFee + foodFee;

        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";
        final String RESET = "\u001B[0m";

        final int wItem = 25;
        final int wAmount = 12;

        // Top border
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wItem) + "s", "─".repeat(wItem));
        System.out.printf("┬%" + (-wAmount) + "s┐\n", "─".repeat(wAmount));
        System.out.print(RESET);

        // Header
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wItem + "s", "ITEM");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wAmount + "s", "AMOUNT");
        System.out.println(BLUE + "│" + RESET);

        // Header separator
        System.out.print(BLUE);
        System.out.printf("├%" + (-wItem) + "s", "─".repeat(wItem));
        System.out.printf("┼%" + (-wAmount) + "s┤\n", "─".repeat(wAmount));
        System.out.print(RESET);

        // PC fee
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wItem + "s", "PC (" + pc.getPcNumber() + ")");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wAmount + ".0f", pcFee);
        System.out.println(BLUE + "│" + RESET);

        // Food orders
        for (Order o : orders) {
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wItem + "s", "Order #" + o.getOrderId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wAmount + ".0f", o.getTotalAmount());
            System.out.println(BLUE + "│" + RESET);
        }

        // Total separator
        System.out.print(BLUE);
        System.out.printf("├%" + (-wItem) + "s", "─".repeat(wItem));
        System.out.printf("┼%" + (-wAmount) + "s┤\n", "─".repeat(wAmount));
        System.out.print(RESET);

        // Total row
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wItem + "s", "TOTAL");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wAmount + ".0f", total);
        System.out.println(BLUE + "│" + RESET);

        // Bottom border
        System.out.print(BLUE);
        System.out.printf("└%" + (-wItem) + "s", "─".repeat(wItem));
        System.out.printf("┴%" + (-wAmount) + "s┘\n", "─".repeat(wAmount));
        System.out.print(RESET);

        // Finish session
        this.bookingService.finishSession(bookingId, java.time.LocalDateTime.now().toString(), total);
        System.out.println(GREEN + "Session completed!" + RESET);
    }
}