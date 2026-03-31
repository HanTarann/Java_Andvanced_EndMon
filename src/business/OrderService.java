package business;

import dao.OrderDAO;
import dao.OrderItemDAO;
import dao.ServiceDAO;
import entity.Order;
import entity.RevenueReport;
import entity.Service;
import entity.TopItemReport;

import java.util.List;

public class OrderService {
    private final OrderDAO orderDAO = new OrderDAO();
    private final OrderItemDAO orderItemDAO = new OrderItemDAO();
    private final ServiceDAO serviceDAO = new ServiceDAO();

    // ================= ORDER FOOD =================
    public boolean orderFood(int bookingId, int userId, int serviceId, int quantity) {

        // lấy thông tin service
        Service service = this.serviceDAO.getById(serviceId);
        if (service == null) {
            return false;
        }

        // tạo order với bookingId đúng session
        int orderId = this.orderDAO.createOrder(bookingId, userId);
        if (orderId == -1) {
            return false;
        }

        // thêm món vào order
        double price = service.getPrice();
        this.orderItemDAO.addOrderItem(orderId, serviceId, quantity, price);

        // update tổng tiền
        this.orderDAO.updateTotalAmount(orderId, price * quantity);

        return true;
    }

    // ================= ORDER HISTORY =================
    public List<Order> getOrderHistoryByUser(int userId) {
        return this.orderDAO.getOrderHistoryByUser(userId);
    }

    public List<Order> getOrdersByBookingId(int bookingId) {
        return this.orderDAO.getOrdersWithItemsByBookingId(bookingId); // DAO phải có method này
    }

    //STAFF
    public void updateStatus(int orderId, String status) {
        this.orderDAO.updateStatus(orderId, status);
    }

    public List<RevenueReport> getRevenueByDate() {
        return orderDAO.getRevenueByDate();
    }

    public List<TopItemReport> getTopSellingItems() {
        return orderDAO.getTopSellingItems();
    }
}