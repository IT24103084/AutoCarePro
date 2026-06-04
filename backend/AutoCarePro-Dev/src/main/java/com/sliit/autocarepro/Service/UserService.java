package com.sliit.autocarepro.Service;

import com.sliit.autocarepro.Model.User;
import java.util.List;

public interface UserService {
    String registerUser(User user);
    List<User> getAllUsers();
    void updateUser(User user, String id);
    void deleteUser(String id);
    User loginUser(String email, String password);
}