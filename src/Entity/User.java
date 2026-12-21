package src.Entity;


import java.math.BigDecimal;

public class User {
    int id;
    String name;
    String password;
    BigDecimal balance;

    public User() {
    }

    public User(int id, String name, String password,BigDecimal balance) {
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

    public String toString()
    {
        return id + " " + name + " " + password + " " + balance;
    }


}