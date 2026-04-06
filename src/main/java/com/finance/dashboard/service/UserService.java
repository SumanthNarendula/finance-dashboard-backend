package com.finance.dashboard.service;

import com.finance.dashboard.entity.User;
import java.util.List;

public interface UserService {
    User create(User user);
    List<User> getAll();
    User update(Long id, User user);
    User toggleStatus(Long id);
    void resetPassword(String email, String newPassword);
}