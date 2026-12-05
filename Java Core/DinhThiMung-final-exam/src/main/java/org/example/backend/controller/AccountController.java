package org.example.backend.controller;

import org.example.backend.service.IAccountService;
import org.example.backend.service.impl.AccountServiceImpl;

public class AccountController {
    private final IAccountService service = new AccountServiceImpl();

    /**
     * Gọi service để kiểm tra đăng nhập.
     *
     * @return true nếu đăng nhập thành công
     * @throws Exception nếu validation hoặc truy vấn bị lỗi
     */
    public boolean login(String email, String password) throws Exception {
        return service.login(email, password);
    }
}
