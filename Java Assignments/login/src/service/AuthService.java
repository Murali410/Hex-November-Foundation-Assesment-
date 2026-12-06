package service;

import entity.User;
import repository.UserRepository;

public class AuthService {
    UserRepository userRepository = new UserRepository();

    public boolean processLogin(String username, String password) {
        User[] users = userRepository.getAllUsers();
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password))
                return true;
        }
        return false;
    }
}
