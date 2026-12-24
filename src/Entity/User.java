package src.Entity;


import java.math.BigDecimal;
import java.util.UUID;

public class User {
    final private UUID id;
    final private String name;
    final private String password;
    private BigDecimal balance;

    public User(UUID id, String name, String password, BigDecimal balance) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.balance = balance;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(final BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", balance=" + balance +
                '}';
    }
}