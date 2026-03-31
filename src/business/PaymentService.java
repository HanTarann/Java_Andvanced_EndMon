package business;

import dao.TransactionDAO;
import dao.UserDAO;
import entity.Transaction;
import entity.User;

public class PaymentService {
    private final UserDAO userDAO = new UserDAO();
    private final TransactionDAO transactionDAO = new TransactionDAO();

    // Nạp tiền
    public boolean deposit(int userId, double amount) {
        User user = this.userDAO.loginById(userId); // cần thêm method loginById trong UserDAO
        if (user == null) return false;

        double newBalance = user.getBalance() + amount;
        user.setBalance(newBalance);

        boolean updated = this.userDAO.updateBalance(user);
        if (!updated) return false;

        Transaction t = new Transaction(userId, amount, "DEPOSIT", "Nạp tiền vào tài khoản");
        return this.transactionDAO.addTransaction(t);
    }

    // Thanh toán khi book PC hoặc order
    public boolean pay(int userId, double amount, String type, String description) {
        User user = this.userDAO.loginById(userId);
        if (user == null) return false;
        if (user.getBalance() < amount) return false;

        user.setBalance(user.getBalance() - amount);
        boolean updated = this.userDAO.updateBalance(user);
        if (!updated) return false;

        Transaction t = new Transaction(userId, amount, type, description);
        return this.transactionDAO.addTransaction(t);
    }
}