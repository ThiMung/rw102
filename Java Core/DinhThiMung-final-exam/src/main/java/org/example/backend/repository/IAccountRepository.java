package org.example.backend.repository;

import java.sql.SQLException;

public interface IAccountRepository {
    /**
     * Kiểm tra thông tin đăng nhập của người dùng
     * @return true nếu email và mật khẩu đúng, false nếu ngược lại
     * @throws SQLException lỗi kết nối hoặc truy vấn CSDL
     */
    boolean login(String email, String password) throws SQLException;
}
