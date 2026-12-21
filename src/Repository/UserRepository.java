package src.Repository;

import src.Entity.User;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {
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
}
