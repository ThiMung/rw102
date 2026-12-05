package org.example.backend.service.impl;

import org.example.backend.repository.IAccountRepository;
import org.example.backend.repository.impl.AccountRepositoryImpl;
import org.example.backend.service.IAccountService;

public class AccountServiceImpl implements IAccountService {
    private final IAccountRepository repository = new AccountRepositoryImpl();

    @Override
    public boolean login(String email, String password) throws Exception {
        if (email == null || email.trim().isEmpty()) {
            throw new Exception("Email không được để trống!");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new Exception("Mật khẩu không được để trống!");
        }
        return repository.login(email, password);
    }
}
