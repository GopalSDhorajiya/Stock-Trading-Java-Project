package src.Repository;

import src.Entity.User;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {
    private String filepath = "D:\\Company\\pirimid\\02Core-java\\Stock-Trading-Java-Project\\data\\users.txt";

    public List<User> getalluser() {
        List<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("D:\\Company\\pirimid\\02Core-java\\Stock-Trading-Java-Project\\data\\users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                users.add(new User(Integer.parseInt(data[0]), data[1], data[2], BigDecimal.valueOf(Float.parseFloat(data[3]))));
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return users;
    }

    public void updateUser(User user) {
        try {
            int lineNumber = user.getId() - 1;
            Path path = Path.of(this.filepath);
            List<String> lines = Files.readAllLines(path);
            String newStockEntry = user.getId() + "," + user.getName() + ","
                    + user.getPassword() + "," + user.getBalance().toString();
            lines.set(lineNumber, newStockEntry);
            Files.write(path, lines);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public Optional<User> getById(int id) {
        try {
            int lineNumber = id - 1;
            Path path = Path.of(this.filepath);
            List<String> lines = Files.readAllLines(path);
            String[] userEntry = lines.get(lineNumber).split(",");
            return Optional.of(new User(Integer.parseInt(userEntry[0]), userEntry[1], userEntry[2], new BigDecimal(Integer.parseInt(userEntry[3]))));
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return Optional.empty();
    }
}
