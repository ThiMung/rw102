package org.example.backend.service;

public interface IAccountService {
    /**
     * Kiểm tra đăng nhập
     * @return true nếu đăng nhập thành công
     * @throws Exception lỗi trong quá trình xử lý
     */
    boolean login(String email, String password) throws Exception;
}
