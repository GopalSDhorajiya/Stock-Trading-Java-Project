package src.Repository.FileImpl;

import src.Entity.User;
import src.Repository.UserRepository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class UserRepositoryImpl implements UserRepository {
    private final String filepath = ".\\data\\users.txt";

    public List<User> getAlluser() {
        List<User> users = new ArrayList<>();
        Path path = Path.of("data","users.txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(path.toFile()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                users.add(new User(UUID.fromString(data[0]), data[1], data[2], BigDecimal.valueOf(Float.parseFloat(data[3]))));
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return users;
    }

    public void updateUser(User user) {
        try {
            Path path = Path.of(this.filepath);
            String newStockEntry = user.getId() + "," + user.getName() + ","
                    + user.getPassword() + "," + user.getBalance().toString();
            List<String> lines = Files.readAllLines(path);
            for (int i = 0 ; i<lines.size() ; i++) {
                String[] data = lines.get(i).split(",");
                if(UUID.fromString(data[0]).equals(user.getId()))
                {
                    lines.set(i, newStockEntry);
                    Files.write(path, lines);
                    return;
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public Optional<User> getById(UUID id) {
        try {
            Path path = Path.of(this.filepath);
            List<String> lines = Files.readAllLines(path);
            for (int i = 0 ; i<lines.size() ; i++) {
                String[] userEntry = lines.get(i).split(",");
                if(UUID.fromString(userEntry[0]).equals(id))
                {
                    return Optional.of(new User(UUID.fromString(userEntry[0]), userEntry[1], userEntry[2], new BigDecimal(Integer.parseInt(userEntry[3]))));
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return Optional.empty();
    }
}
