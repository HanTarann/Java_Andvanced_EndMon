package presentation;

import business.AuthService;
import entity.User;

import java.util.Scanner;

public class AuthMenu {

    Scanner sc = new Scanner(System.in);
    AuthService authService = new AuthService();

    final String RESET = "\u001B[0m";
    final String BLUE = "\u001B[34m";
    final String GREEN = "\u001B[32m";
    final String YELLOW = "\u001B[33m";
    final String RED = "\u001B[31m";

    // ================= LOGIN =================
    public void login() {

        System.out.println(this.BLUE + "┌──────────────────────── LOGIN  ────────────────────────┐" + this.RESET);
        System.out.println(this.BLUE + "│                                                        │" + this.RESET);
        System.out.println(this.BLUE + "│           Welcome to Cyber Management System           │" + this.RESET);
        System.out.println(this.BLUE + "│                                                        │" + this.RESET);
        System.out.println(this.BLUE + "└────────────────────────────────────────────────────────┘" + this.RESET);

        System.out.print(this.GREEN + "Username : " + this.RESET);
        String username = this.sc.nextLine();

        System.out.print(this.GREEN + "Password : " + this.RESET);
        String password = this.sc.nextLine();

        User user = this.authService.login(username, password);

        if (user == null) {
            System.out.println(this.RED + "Login failed!" + this.RESET);
            return;
        }

        System.out.println(this.GREEN + "Login success!" + this.RESET);

        switch (user.getRole()) {

            case "ADMIN":
                new AdminMenu().menu();
                break;

            case "STAFF":
                new StaffMenu().menu();
                break;

            default:
                new CustomerMenu().menu(user.getUserId());
        }
    }


    // ================= REGISTER =================
    public void register() {

        System.out.println(this.BLUE + "┌─────────────────────── REGISTER  ──────────────────────┐" + this.RESET);
        System.out.println(this.BLUE + "│                                                        │" + this.RESET);
        System.out.println(this.BLUE + "│          Create account for Cyber System               │" + this.RESET);
        System.out.println(this.BLUE + "│                                                        │" + this.RESET);
        System.out.println(this.BLUE + "└────────────────────────────────────────────────────────┘" + this.RESET);

        System.out.print(this.GREEN + "Username  : " + this.RESET);
        String username = this.sc.nextLine().trim();
        if (username.isEmpty() || !username.matches("[a-zA-Z0-9]{3,}")) {
            System.out.println(this.RED + "⚠ Username không hợp lệ! Phải ≥3 ký tự, chỉ gồm chữ và số." + this.RESET);
            return;
        }

        System.out.print(this.GREEN + "Password  : " + this.RESET);
        String password = this.sc.nextLine();
        if (password.length() < 6) {
            System.out.println(this.RED + "⚠ Password phải ≥6 ký tự!" + this.RESET);
            return;
        }

        System.out.print(this.GREEN + "Full name : " + this.RESET);
        String fullname = this.sc.nextLine().trim();
        if (fullname.isEmpty()) {
            System.out.println(this.RED + "⚠ Full name không được để trống!" + this.RESET);
            return;
        }

        System.out.print(this.GREEN + "Phone     : " + this.RESET);
        String phone = this.sc.nextLine().trim();
        if (!phone.matches("\\d{9,12}")) {
            System.out.println(this.RED + "⚠ Phone không hợp lệ! Phải từ 9–12 chữ số." + this.RESET);
            return;
        }

        boolean result = this.authService.register(username, password, fullname, phone);

        if (result)
            System.out.println(this.GREEN + "Register success!" + this.RESET);
        else
            System.out.println(this.YELLOW + "Register failed!" + this.RESET);
    }
}