package business;

import dao.BookingDAO;
import entity.Booking;
import entity.Order;

import java.time.LocalDateTime;
import java.util.List;

public class BookingService {

    private final BookingDAO bookingDAO = new BookingDAO();
    private final PCService pcService = new PCService();
    private final OrderService orderService = new OrderService();

    // ================= BOOK PC (CUSTOMER) =================
    public int bookPC(int userId, int pcId, int hours) {
        String startTime = LocalDateTime.now().toString();
        int bookingId = this.bookingDAO.createBooking(userId, pcId, hours, startTime);

        if (bookingId != -1) {
            this.pcService.changeStatus(pcId, "IN_USE");
        }

        return bookingId;
    }

    // ================= FINISH SESSION =================
    public void finishSession(int bookingId, String endTime, double totalCost) {
        Booking booking = this.bookingDAO.getById(bookingId);
        if (booking == null) {
            System.out.println("Error: Booking not found!");
            return;
        }

        this.bookingDAO.finishBooking(bookingId, endTime, totalCost);
        this.pcService.changeStatus(booking.getPcId(), "AVAILABLE");
    }

    // ================= GETTERS =================
    public Booking getBookingById(int bookingId) {
        return this.bookingDAO.getById(bookingId);
    }

    public List<Order> getOrdersByBookingId(int bookingId) {
        return this.orderService.getOrdersByBookingId(bookingId);
    }

    //STAFF
    public void updateStatus(int bookingId, String status) {
        this.bookingDAO.updateStatus(bookingId, status);
    }

    public List<Booking> getBookingsByStatus(String status) {
        return this.bookingDAO.getBookingsByStatus(status);
    }
    
    public List<Booking> getAllBookings() {
        return this.bookingDAO.getAllBookings();
    }
}