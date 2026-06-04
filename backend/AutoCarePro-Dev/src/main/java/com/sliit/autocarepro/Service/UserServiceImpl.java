package com.sliit.autocarepro.Service;

import com.sliit.autocarepro.Model.User;
import com.sliit.autocarepro.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    public String registerUser(User user) {
        // Default role to USER if not set
        if (user.getrole() == null || user.getrole().isEmpty()) {
            user.setrole("USER");
        }
        // ✅ Auto-generate customId like USER-001
        long count = userRepository.count() + 1;
        String customId = String.format("USER-%03d", count);
        user.setCustomId(customId);

        userRepository.save(user);
        return "Registration Successful";
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void updateUser(User user, String id) {
        userRepository.findById(id).ifPresent(existing -> {
            existing.setName(user.getName());
            existing.setEmail(user.getEmail());
            existing.setPhone(user.getPhone());
            if (user.getrole() != null) existing.setrole(user.getrole());
            if (user.getpassword() != null && !user.getpassword().isEmpty()) {
                existing.setpassword(user.getpassword());
            }
            userRepository.save(existing);
        });
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }

    public User loginUser(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(u -> u.getpassword().equals(password))
                .orElse(null);
    }
}