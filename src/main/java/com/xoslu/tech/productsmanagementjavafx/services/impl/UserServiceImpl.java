package com.xoslu.tech.productsmanagementjavafx.services.impl;

import com.xoslu.tech.productsmanagementjavafx.config.DB;
import com.xoslu.tech.productsmanagementjavafx.entities.User;
import com.xoslu.tech.productsmanagementjavafx.services.UserService;
import com.xoslu.tech.productsmanagementjavafx.tools.Utils;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserServiceImpl implements UserService {

    private DB db = new DB();
    private ResultSet rs;

    @Override
    public boolean createUser(User user) {
        String hashedPassword = Utils.hashPassword(user.getPassword());
        String sql = "INSERT INTO users (username, password, firstname, lastname) VALUES (?, ?, ?, ?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, user.getUsername());
            db.getPstm().setString(2, hashedPassword);
            db.getPstm().setString(3, user.getFirstName());
            db.getPstm().setString(4, user.getLastName());
            int rowsAffected = db.executeMaj();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User getUserByUsername(String username) {
        User user = null;
        String sql = "SELECT * FROM users WHERE username = ?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, username);
            rs = db.executeSelect();
            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setFirstName(rs.getString("firstname"));
                user.setLastName(rs.getString("lastname"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        return user;
    }
}
