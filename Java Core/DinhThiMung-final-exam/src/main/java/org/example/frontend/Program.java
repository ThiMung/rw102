package org.example.frontend;

import org.example.backend.controller.AccountController;
import org.example.utils.JDBCUtils;
import org.example.utils.ScannerUtils;

// Chương trình chính của hệ thống quản lý sinh viên

public class Program {
    private static final AccountController ACCOUNT_CONTROLLER = new AccountController();

    /**
     * Hàm đăng nhập trước khi vào menu chính
     * @return true nếu đăng nhập thành công, false nếu thất bại
     */
    private static boolean login() {
        System.out.println("\n=== HỆ THỐNG QUẢN LÝ SINH VIÊN ===");
        System.out.println("=== ĐĂNG NHẬP ===");

        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Email: ");
            String email = ScannerUtils.inputString();
            System.out.print("Password: ");
            String password = ScannerUtils.inputString();

            try {
                boolean isLoginSuccess = ACCOUNT_CONTROLLER.login(email, password);
                if (isLoginSuccess) {
                    System.out.println("Đăng nhập thành công!");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }

            System.out.println("Email hoặc mật khẩu không đúng. Lần thử còn lại: " + (3 - attempt));
            if (attempt == 3) {
                break;
            }
        }

        System.out.println("Bạn đã nhập sai quá 3 lần. Chương trình sẽ thoát.");
        return false;
    }

    public static void main(String[] args) {
        if (!login()) {
            JDBCUtils.closeConnection();
            return;
        }

        StudentFunction studentFunction = new StudentFunction();

        while (true) {
            System.out.println("\n+-------------------------------------------------+");
            System.out.println("|            MỜI BẠN CHỌN CHỨC NĂNG               |");
            System.out.println("+-------------------------------------------------+");
            System.out.println("| 1. Xem danh sách thông tin sinh viên            |");
            System.out.println("| 2. Thêm sinh viên mới                           |");
            System.out.println("| 3. Cập nhật chuyên ngành cho sinh viên          |");
            System.out.println("| 4. Xóa sinh viên theo ID                        |");
            System.out.println("| 5. Tìm kiếm sinh viên theo chuyên ngành         |");
            System.out.println("| 6. Chức năng kiểm tra Password                  |");
            System.out.println("| 7. Exit                                         |");
            System.out.println("+-------------------------------------------------+");
            System.out.print("Lựa chọn của bạn: ");

            int choice = ScannerUtils.inputInt("Lựa chọn phải là số nguyên từ 1 đến 7: ");
            switch (choice) {
                case 1:
                    studentFunction.showAllStudents();
                    break;
                case 2:
                    studentFunction.createStudent();
                    break;
                case 3:
                    studentFunction.updateMajor();
                    break;
                case 4:
                    studentFunction.deleteStudent();
                    break;
                case 5:
                    studentFunction.searchByMajor();
                    break;
                case 6:
                    studentFunction.checkPassword();
                    break;
                case 7:
                    System.out.println("Thoát chương trình.");
                    JDBCUtils.closeConnection();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại!");
            }
        }
    }
}
