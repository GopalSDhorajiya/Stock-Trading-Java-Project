package src.Services.Impl;

import src.Entity.User;
import src.Repository.UserRepository;
import src.Services.UserServices;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class UserServicesImpl implements UserServices {
    UserRepository userRepository;

    public UserServicesImpl(final UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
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
    @Override
    public void addAmmount(User user,BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO)<=0)
        {
            throw new RuntimeException("Amount can't be negative");
        }
        user.addBalance(amount);
        userRepository.updateUser(user);
    }
    @Override
    public void deductAmmount(User user, BigDecimal ammount) {
        user.deductBalance(ammount);
        userRepository.updateUser(user);
    }
}
