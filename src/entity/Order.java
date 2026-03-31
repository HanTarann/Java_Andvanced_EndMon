package entity;

public class Order {

    private int orderId;
    private Integer bookingId;
    private Integer userId;
    private String status;
    private double totalAmount;
    private String createdAt;

    // Thêm để map chi tiết món ăn từ order_items
    private String serviceName;
    private int quantity;

    public Order() {
    }

    public Order(int orderId, Integer bookingId, Integer userId, String status, double totalAmount) {
        this.orderId = orderId;
        this.bookingId = bookingId;
        this.userId = userId;
        this.status = status;
        this.totalAmount = totalAmount;
    }

    public Order(int orderId, Integer bookingId, Integer userId, String status, double totalAmount, String createdAt) {
        this(orderId, bookingId, userId, status, totalAmount);
        this.createdAt = createdAt;
    }

    // ========== GETTER / SETTER ==========
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}