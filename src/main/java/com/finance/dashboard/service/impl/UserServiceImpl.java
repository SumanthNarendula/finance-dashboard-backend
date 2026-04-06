package com.finance.dashboard.service.impl;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.finance.dashboard.entity.User;
import com.finance.dashboard.repository.UserRepository;
import com.finance.dashboard.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	private final PasswordEncoder passwordEncoder;

    private final UserRepository repo;

    public User create(User user) {
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User update(Long id, User user) {
        user.setId(id);
        return repo.save(user);
    }

    public User toggleStatus(Long id) {
        User u = repo.findById(id).orElseThrow();
        u.setActive(!u.isActive());
        return repo.save(u);
    }
    @Override
    public void resetPassword(String email, String newPassword) {

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));

        repo.save(user);
    }
}