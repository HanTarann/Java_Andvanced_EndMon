package business;

import dao.UserDAO;
import entity.User;
import utils.PasswordUtils;

public class AuthService {
    private final UserDAO userDAO = new UserDAO();
    // REGISTER
    public boolean register(String username, String password, String name, String phone) {
        if (password == null || password.length() < 6) {
            System.out.println("Password phải >= 6 ký tự");
            return false;
        }

        String hashPassword = PasswordUtils.hashPassword(password);

        User user = new User(username, hashPassword, name, phone, "CUSTOMER");

        boolean result = userDAO.register(user);

        if (result) {
            System.out.println("Đăng ký thành công!");
        } else {
            System.out.println("Username đã tồn tại!");
        }

        return result;
    }


    // LOGIN
    public User login(String username, String password) {
        User user = userDAO.login(username);

        if (user == null) {
            return null;
        }

        String hashPassword = PasswordUtils.hashPassword(password);

        if (!hashPassword.equals(user.getPasswordHash())) {
            System.out.println("Sai mật khẩu!");
            return null;
        }

        return user;
    }
}