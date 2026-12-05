package org.example.backend.repository.impl;

import org.example.backend.repository.IAccountRepository;
import org.example.utils.JDBCUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountRepositoryImpl implements IAccountRepository {

    @Override
    public boolean login(String email, String password) throws SQLException {
        String sql = "SELECT password FROM Account WHERE email = ?";

        try (Connection connection = JDBCUtils.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, email.trim());

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String savedPassword = resultSet.getString("password");
                    return savedPassword != null && savedPassword.equals(password);
                }
            }
        }
        return false;
    }
}
