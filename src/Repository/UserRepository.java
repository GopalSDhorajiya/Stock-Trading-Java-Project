package src.Repository;

import src.Entity.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    List<User> getAlluser();
    void updateUser(User user);
    Optional<User> getById(UUID id);
}
