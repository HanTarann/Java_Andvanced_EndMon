package presentation;

import business.BookingService;
import business.OrderService;
import entity.Booking;
import entity.Order;
import entity.RevenueReport;
import entity.TopItemReport;

import java.util.List;
import java.util.Scanner;

public class StaffMenu {

    Scanner sc = new Scanner(System.in);
    BookingService bookingService = new BookingService();
    OrderService orderService = new OrderService();

    public void menu() {

        while (true) {
            this.viewStaffMenu();

            int choice = this.sc.nextInt();

            switch (choice) {

                case 1:
                    this.viewAllBookings();
                    break;

                case 2:
                    this.updateBookingStatus();
                    break;

                case 3:
                    this.updateOrderStatus();
                    break;

                case 4:
                    this.reportRevenueByDate();
                    break;

                case 5:
                    this.reportTopSellingItems();
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void viewStaffMenu() {
        final String BLUE = "\u001B[34m";
        final String YELLOW = "\u001B[33m";
        final String RESET = "\u001B[0m";

        String[] actions = {
                "View PC & Booking status",
                "Update booking status",
                "Update F&B order status",
                "Report revenue by date",
                "Report top selling items",
                "Logout"
        };
        final int width = 50;

        System.out.println(BLUE + "┌" + "─".repeat(width) + "┐" + RESET);

        final String title = "STAFF MENU";
        int padding = (width - title.length()) / 2;
        System.out.println(BLUE + "│" + RESET
                + " ".repeat(padding) + title + " ".repeat(width - padding - title.length())
                + BLUE + "│" + RESET);

        System.out.println(BLUE + "├" + "─".repeat(width) + "┤" + RESET);

        for (int i = 0; i < actions.length; i++) {
            String line = String.format("%d. %-45s", i + 1, actions[i]);
            System.out.println(BLUE + "│" + RESET + line + " ".repeat(width - line.length()) + BLUE + "│" + RESET);
        }

        System.out.println(BLUE + "└" + "─".repeat(width) + "┘" + RESET);

        System.out.print(YELLOW + "Choose: " + RESET);
    }

    private void viewAllBookings() {
        List<Booking> list = this.bookingService.getAllBookings();
        if (list.isEmpty()) {
            System.out.println("Hiện tại chưa có booking nào!");
            return;
        }

        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";

        final int wId = 5, wUser = 8, wPC = 6, wHours = 6, wStatus = 12;

        // Header
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┬%" + (-wUser) + "s", "─".repeat(wUser));
        System.out.printf("┬%" + (-wPC) + "s", "─".repeat(wPC));
        System.out.printf("┬%" + (-wHours) + "s", "─".repeat(wHours));
        System.out.printf("┬%" + (-wStatus) + "s┐\n", "─".repeat(wStatus));
        System.out.print(RESET);

        // Column names
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wId + "s", "ID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wUser + "s", "UserID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wPC + "s", "PCID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wHours + "s", "Hours");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wStatus + "s", "Status");
        System.out.println(BLUE + "│" + RESET);

        // Divider
        System.out.print(BLUE);
        System.out.printf("├%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┼%" + (-wUser) + "s", "─".repeat(wUser));
        System.out.printf("┼%" + (-wPC) + "s", "─".repeat(wPC));
        System.out.printf("┼%" + (-wHours) + "s", "─".repeat(wHours));
        System.out.printf("┼%" + (-wStatus) + "s┤\n", "─".repeat(wStatus));
        System.out.print(RESET);

        // Rows
        for (Booking b : list) {
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wId + "d", b.getBookingId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wUser + "d", b.getUserId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wPC + "d", b.getPcId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wHours + "d", b.getHours());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wStatus + "s", b.getStatus());
            System.out.println(BLUE + "│" + RESET);
        }

        // Footer
        System.out.print(BLUE);
        System.out.printf("└%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┴%" + (-wUser) + "s", "─".repeat(wUser));
        System.out.printf("┴%" + (-wPC) + "s", "─".repeat(wPC));
        System.out.printf("┴%" + (-wHours) + "s", "─".repeat(wHours));
        System.out.printf("┴%" + (-wStatus) + "s┘\n", "─".repeat(wStatus));
        System.out.print(RESET);
    }

    private void updateBookingStatus() {
        System.out.print("Enter booking ID to update: ");
        int bookingId = this.sc.nextInt();
        Booking booking = this.bookingService.getBookingById(bookingId);
        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }

        System.out.println("Current status: " + booking.getStatus());
        String newStatus = switch (booking.getStatus()) {
            case "PENDING" -> "CONFIRMED";
            case "CONFIRMED" -> "SERVING";
            case "SERVING" -> "COMPLETED";
            default -> null;
        };

        if (newStatus == null) {
            System.out.println("Cannot update status further!");
            return;
        }

        this.bookingService.updateStatus(bookingId, newStatus);
        System.out.println("Booking status updated to: " + newStatus);
    }

    private void updateOrderStatus() {
        List<Booking> allBookings = this.bookingService.getAllBookings();
        if (allBookings.isEmpty()) {
            System.out.println("Hiện tại chưa có booking nào!");
            return;
        }

        // Hiển thị bảng booking để staff chọn
        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";
        final int wBId = 5, wUser = 8, wPC = 6, wStatus = 12;

        System.out.println("\n--- All Bookings ---");
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wBId) + "s", "─".repeat(wBId));
        System.out.printf("┬%" + (-wUser) + "s", "─".repeat(wUser));
        System.out.printf("┬%" + (-wPC) + "s", "─".repeat(wPC));
        System.out.printf("┬%" + (-wStatus) + "s┐\n", "─".repeat(wStatus));
        System.out.print(RESET);

        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wBId + "s", "BID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wUser + "s", "UserID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wPC + "s", "PCID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wStatus + "s", "Status");
        System.out.println(BLUE + "│" + RESET);

        System.out.print(BLUE);
        System.out.printf("├%" + (-wBId) + "s", "─".repeat(wBId));
        System.out.printf("┼%" + (-wUser) + "s", "─".repeat(wUser));
        System.out.printf("┼%" + (-wPC) + "s", "─".repeat(wPC));
        System.out.printf("┼%" + (-wStatus) + "s┤\n", "─".repeat(wStatus));
        System.out.print(RESET);

        for (Booking b : allBookings) {
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wBId + "d", b.getBookingId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wUser + "d", b.getUserId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wPC + "d", b.getPcId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wStatus + "s", b.getStatus());
            System.out.println(BLUE + "│" + RESET);
        }

        System.out.print(BLUE);
        System.out.printf("└%" + (-wBId) + "s", "─".repeat(wBId));
        System.out.printf("┴%" + (-wUser) + "s", "─".repeat(wUser));
        System.out.printf("┴%" + (-wPC) + "s", "─".repeat(wPC));
        System.out.printf("┴%" + (-wStatus) + "s┘\n", "─".repeat(wStatus));
        System.out.print(RESET);

        // Chọn booking
        System.out.print("Enter booking ID to view orders: ");
        int bookingId = this.sc.nextInt();
        List<Order> orders = this.orderService.getOrdersByBookingId(bookingId);
        if (orders.isEmpty()) {
            System.out.println("No orders found for this booking.");
            return;
        }

        // Hiển thị bảng order
        final int wOId = 6, wUserO = 8, wTotal = 10, wOStatus = 12;
        System.out.println("\n--- Orders for Booking " + bookingId + " ---");
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wOId) + "s", "─".repeat(wOId));
        System.out.printf("┬%" + (-wUserO) + "s", "─".repeat(wUserO));
        System.out.printf("┬%" + (-wTotal) + "s", "─".repeat(wTotal));
        System.out.printf("┬%" + (-wOStatus) + "s┐\n", "─".repeat(wOStatus));
        System.out.print(RESET);

        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wOId + "s", "OID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wUserO + "s", "UserID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wTotal + "s", "Total");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wOStatus + "s", "Status");
        System.out.println(BLUE + "│" + RESET);

        System.out.print(BLUE);
        System.out.printf("├%" + (-wOId) + "s", "─".repeat(wOId));
        System.out.printf("┼%" + (-wUserO) + "s", "─".repeat(wUserO));
        System.out.printf("┼%" + (-wTotal) + "s", "─".repeat(wTotal));
        System.out.printf("┼%" + (-wOStatus) + "s┤\n", "─".repeat(wOStatus));
        System.out.print(RESET);

        for (Order o : orders) {
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wOId + "d", o.getOrderId());
            System.out.print(BLUE + "│" + RESET);
            Booking booking = this.bookingService.getBookingById(bookingId);
            Integer userId = booking != null ? booking.getUserId() : null;
            System.out.printf(GREEN + "%-" + wUserO + "d", userId != null ? userId : 0);
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wTotal + ".0f", o.getTotalAmount());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wOStatus + "s", o.getStatus());
            System.out.println(BLUE + "│" + RESET);
        }

        System.out.print(BLUE);
        System.out.printf("└%" + (-wOId) + "s", "─".repeat(wOId));
        System.out.printf("┴%" + (-wUserO) + "s", "─".repeat(wUserO));
        System.out.printf("┴%" + (-wTotal) + "s", "─".repeat(wTotal));
        System.out.printf("┴%" + (-wOStatus) + "s┘\n", "─".repeat(wOStatus));
        System.out.print(RESET);

        // Chọn order để cập nhật
        System.out.print("Enter order ID to update: ");
        int orderId = this.sc.nextInt();
        Order order = orders.stream().filter(o -> o.getOrderId() == orderId).findFirst().orElse(null);
        if (order == null) {
            System.out.println("Order not found!");
            return;
        }

        String newStatus = switch (order.getStatus()) {
            case "PENDING" -> "PREPARING";
            case "PREPARING" -> "SERVED";
            case "SERVED" -> "PAID";
            default -> null;
        };

        if (newStatus == null) {
            System.out.println("Cannot update order status further!");
            return;
        }

        this.orderService.updateStatus(orderId, newStatus);
        System.out.println("Order status updated to: " + newStatus);
    }

    private void reportRevenueByDate() {
        List<RevenueReport> list = this.orderService.getRevenueByDate();
        if (list.isEmpty()) {
            System.out.println("Không có dữ liệu doanh thu!");
            return;
        }

        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";
        final int wDate = 12, wRevenue = 12;

        System.out.println("\n=== Revenue by Date ===");
        // Header
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wDate) + "s", "─".repeat(wDate));
        System.out.printf("┬%" + (-wRevenue) + "s┐\n", "─".repeat(wRevenue));
        System.out.print(RESET);

        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wDate + "s", "Date");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wRevenue + "s", "Revenue");
        System.out.println(BLUE + "│" + RESET);

        // Divider
        System.out.print(BLUE);
        System.out.printf("├%" + (-wDate) + "s", "─".repeat(wDate));
        System.out.printf("┼%" + (-wRevenue) + "s┤\n", "─".repeat(wRevenue));
        System.out.print(RESET);

        // Rows
        for (RevenueReport r : list) {
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wDate + "s", r.getDate());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wRevenue + ".0f", r.getRevenue());
            System.out.println(BLUE + "│" + RESET);
        }

        // Footer
        System.out.print(BLUE);
        System.out.printf("└%" + (-wDate) + "s", "─".repeat(wDate));
        System.out.printf("┴%" + (-wRevenue) + "s┘\n", "─".repeat(wRevenue));
        System.out.print(RESET);
    }

    // ==== Thêm case 5: món bán chạy ====
    private void reportTopSellingItems() {
        List<TopItemReport> list = this.orderService.getTopSellingItems(); // dùng DAO mới
        if (list.isEmpty()) {
            System.out.println("Không có dữ liệu món bán chạy!");
            return;
        }

        final String RESET = "\u001B[0m";
        final String BLUE = "\u001B[34m";
        final String GREEN = "\u001B[32m";
        final int wId = 6, wName = 25, wQty = 10;

        System.out.println("\n=== Top Selling Items ===");
        // Header
        System.out.print(BLUE);
        System.out.printf("┌%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┬%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┬%" + (-wQty) + "s┐\n", "─".repeat(wQty));
        System.out.print(RESET);

        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wId + "s", "ID");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wName + "s", "Item Name");
        System.out.print(BLUE + "│" + RESET);
        System.out.printf(GREEN + "%-" + wQty + "s", "Qty Sold");
        System.out.println(BLUE + "│" + RESET);

        // Divider
        System.out.print(BLUE);
        System.out.printf("├%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┼%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┼%" + (-wQty) + "s┤\n", "─".repeat(wQty));
        System.out.print(RESET);

        // Rows
        for (TopItemReport t : list) {
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wId + "d", t.getServiceId());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wName + "s", t.getName());
            System.out.print(BLUE + "│" + RESET);
            System.out.printf(GREEN + "%-" + wQty + "d", t.getQtySold());
            System.out.println(BLUE + "│" + RESET);
        }

        // Footer
        System.out.print(BLUE);
        System.out.printf("└%" + (-wId) + "s", "─".repeat(wId));
        System.out.printf("┴%" + (-wName) + "s", "─".repeat(wName));
        System.out.printf("┴%" + (-wQty) + "s┘\n", "─".repeat(wQty));
        System.out.print(RESET);
    }
}