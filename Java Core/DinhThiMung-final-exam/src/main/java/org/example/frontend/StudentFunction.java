package org.example.frontend;

import org.example.backend.common.StringCommon;
import org.example.backend.controller.StudentController;
import org.example.entity.Student;
import org.example.utils.ScannerUtils;

import java.time.LocalDate;
import java.util.List;

public class StudentFunction {
    private final StudentController controller = new StudentController();

    // In danh sách sinh viên
    private void printTable(List<Student> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Không tìm thấy dữ liệu sinh viên.");
            return;
        }
        System.out.println("+----+-------------------------+------------------------+------------+-----------------------+");
        System.out.printf("| %-2s | %-23s | %-22s | %-10s | %-21s |\n", "ID", "Họ Tên", "Email", "Ngày Sinh", "Chuyên Ngành");
        System.out.println("+----+-------------------------+------------------------+------------+-----------------------+");
        for (Student s : list) {
            System.out.printf("| %-2d | %-23s | %-22s | %-10s | %-21s |\n",
                    s.getStudentId(),
                    s.getFullName(),
                    s.getEmail(),
                    s.getDateOfBirth() != null ? s.getDateOfBirth().toString() : "",
                    s.getMajorName() != null ? s.getMajorName() : "Chưa xếp");
        }
        System.out.println("+----+-------------------------+------------------------+------------+-----------------------+");
    }

    public void showAllStudents() {
        try {
            printTable(controller.getAllStudents());
        } catch (Exception e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }

    public void createStudent() {
        try {
            System.out.print("Nhập họ tên: ");
            String name = ScannerUtils.inputText("Họ tên không được để trống, vui lòng nhập lại: ");
            System.out.print("Nhập email: ");
            String email = ScannerUtils.inputEmail("Email không đúng định dạng, vui lòng nhập lại: ");
            System.out.print("Nhập ngày sinh (YYYY-MM-DD): ");
            String dobStr = ScannerUtils.inputString();
            LocalDate dob = dobStr.isEmpty() ? null : LocalDate.parse(dobStr);
            System.out.print("Nhập Major ID (1: CNTT, 2: QTKD, 3: NNA, 4: Cơ khí): ");
            int majorId = ScannerUtils.inputInt("Major ID phải là số nguyên, vui lòng nhập lại: ");

            if (controller.createStudent(name, email, dob, majorId)) {
                System.out.println("Thêm mới sinh viên thành công!");
            }
        } catch (Exception e) {
            System.err.println("Lỗi thêm sinh viên: " + e.getMessage());
        }
    }

    public void updateMajor() {
        try {
            System.out.print("Nhập ID sinh viên: ");
            int id = ScannerUtils.inputInt("ID sinh viên phải là số nguyên, vui lòng nhập lại: ");
            System.out.print("Nhập Major ID mới: ");
            int majorId = ScannerUtils.inputInt("Major ID phải là số nguyên, vui lòng nhập lại: ");
            if (controller.updateMajor(id, majorId)) {
                System.out.println("Cập nhật chuyên ngành thành công!");
            } else {
                System.out.println("Không tìm thấy ID sinh viên!");
            }
        } catch (Exception e) {
            System.err.println("Lỗi cập nhật: " + e.getMessage());
        }
    }

    public void deleteStudent() {
        try {
            System.out.print("Nhập ID sinh viên cần xóa: ");
            int id = ScannerUtils.inputInt("ID sinh viên phải là số nguyên, vui lòng nhập lại: ");
            if (controller.deleteStudent(id)) {
                System.out.println("Xóa sinh viên thành công!");
            } else {
                System.out.println("Không tìm thấy ID sinh viên!");
            }
        } catch (Exception e) {
            System.err.println("Lỗi xóa: " + e.getMessage());
        }
    }

    public void searchByMajor() {
        try {
            System.out.print("Nhập tên chuyên ngành: ");
            String majorName = ScannerUtils.inputText("Tên chuyên ngành không được để trống, vui lòng nhập lại: ");
            printTable(controller.searchByMajor(majorName));
        } catch (Exception e) {
            System.err.println("Lỗi tìm kiếm: " + e.getMessage());
        }
    }

    public void checkPassword() {
        System.out.print("Nhập Password cần kiểm tra: ");
        String pwd = ScannerUtils.inputString();
        if (StringCommon.isPasswordValid(pwd)) {
            System.out.println("Password HỢP LỆ!");
        } else {
            System.out.println("Password KHÔNG HỢP LỆ (Yêu cầu: 8-20 ký tự, gồm chữ hoa, chữ thường, số, ký tự đặc biệt @#$%^&+!, không chứa khoảng trắng)!");
        }
    }
}