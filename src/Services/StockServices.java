package src.Services;

import src.Entity.StockTransaction;
import src.Entity.User;
import src.Enums.Company;
import src.Repository.UserRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class StockServices {
    private TransactionServices transactionServices = new TransactionServicesImpl();
    private UserRepository userRepository = new UserRepository();

    public int getLatestPrice(Company name) {
        StringBuilder lastLine = new StringBuilder();
        try (RandomAccessFile file = new RandomAccessFile(name.getPath(), "r")) {
            long pointer = file.length() - 2;

            while (pointer >= 0) {
                file.seek(pointer);
                int ch = file.read();
                if (ch == '\n' || ch == '\r') {
                    if (lastLine.length() > 0) break;
                } else {
                    lastLine.append((char) ch);
                }
                pointer--;
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
        String stockEntry = lastLine.reverse().toString();
        String StockPrice = stockEntry.split(",")[0];
        return Integer.parseInt(StockPrice);
    }

    public void genarateSockValue(Company name) {
        try (FileWriter writer = new FileWriter(name.getPath(), true)) {
            // Taking time
            LocalTime localTime = LocalTime.now();
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            String time = localTime.format(dateTimeFormatter);

            // genarate price
            Random rand = new Random();
            String stockPrice = rand.nextInt(90,100) + "";
            writer.write(stockPrice + "," + time + "\n");
        } catch (IOException e) {
            System.out.println("error" + e);
        }
    }

    public void BuyStock(User user, Company name, int quantity) {
        int currentprice = getLatestPrice(name);
        BigDecimal balance = user.getBalance();
        if (balance.compareTo(new BigDecimal(currentprice * quantity)) < 0) {
            System.out.println("Insufficient funds");
            return;
        }
        user.deductBalance(new BigDecimal(quantity * currentprice));
        userRepository.updateUser(user);
        transactionServices.addTransaction(user, name, currentprice, quantity, true);
    }

    public void SellStock(User user, Company name, int quantity) {
        int currentprice = getLatestPrice(name);
        BigDecimal balance = user.getBalance();
        Map<Company, Integer> holdingStack = holdingStockbyuserID(user.getId());
        if (holdingStack.get(name) < quantity) {
            System.out.println("Insufficient Stock");
            return;
        }
        user.addBalance(new BigDecimal(quantity * currentprice));
        userRepository.updateUser(user);
        transactionServices.addTransaction(user, name, currentprice, quantity, false);
    }

    public Map<Company, Integer> holdingStockbyuserID(int user_id) {
        Map<Company, Integer> holdingStock = new HashMap<>();
        List<StockTransaction> transactions = transactionServices.getTransactionbyuserid(user_id);
        for (StockTransaction transaction : transactions) {
            Company company = Company.getEnumbyId(transaction.getCompany_id());
            if (transaction.isBuy()) {

                holdingStock.merge(company, transaction.getStock_quantity(), Integer::sum);
            } else {
                holdingStock.merge(company, -transaction.getStock_quantity(), Integer::sum);
            }
        }
        return holdingStock;
    }
}
