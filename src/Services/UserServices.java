package src.Services;

import src.Entity.User;

import java.math.BigDecimal;
import java.util.Optional;

public interface UserServices {
    Optional<User> login_user(String username, String password);
    void addFundes(User user, BigDecimal amount);
}
