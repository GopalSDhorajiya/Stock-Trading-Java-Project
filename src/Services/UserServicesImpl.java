package src.Services;

import src.Entity.User;
import src.Repository.UserRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class UserServicesImpl implements  UserServices {
    UserRepository userRepository = new UserRepository();

    public Optional<User> login_user(String username, String password) {
        List<User> users = userRepository.getalluser();
        for (User user : users) {
            if (user.getName().equals(username) && user.getPassword().equals(password)) {
                System.out.println("Login successful");
                return Optional.of(user);
            }
        }
        System.out.println("Invalid username or password");
        return Optional.empty();
    }
    public void addFundes(User user,BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO)<=0)
        {
            throw new RuntimeException("Amount can't be negative");
        }
        user.addBalance(amount);
        userRepository.updateUser(user);
    }
}
