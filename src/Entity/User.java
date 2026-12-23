package src.Entity;


import java.math.BigDecimal;

public class User {
    private int id;
    private String name;
    private String password;
    private BigDecimal balance;

    public User() {
    }

    public User(int id, String name, String password, BigDecimal balance) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.balance = balance;
    }

    public int getId() {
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


    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", balance=" + balance +
                '}';
    }

    public void deductBalance(BigDecimal ammount) {
        if (0 > balance.compareTo(ammount)) {
            throw new RuntimeException("Insufficient balance");
        }
        this.balance = this.balance.subtract(ammount);
    }

    public void addBalance(BigDecimal ammount) {
        this.balance = this.balance.add(ammount);
    }

}