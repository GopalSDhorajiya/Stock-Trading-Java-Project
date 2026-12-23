package src.Services;

import src.Entity.Stock;
import src.Entity.StockTransaction;
import src.Entity.User;
import src.Repository.UserRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class StockServicesImpl implements StockServices{
    private TransactionServices transactionServices = new TransactionServicesImpl();
    private UserRepository userRepository = new UserRepository();
    private List<Stock> stocks = Arrays.asList(new Stock(1,"tcs","Energy","TCS")
                                              ,new Stock(2,"reliance","Power","RELIENCE")
                                                ,new  Stock(3,"infosys","It","INFOSYS"));
    public List<Stock> getallStock()
    {
        return  stocks;
    }
    public Stock getById(int company_id) {
        for (Stock stock : stocks)
        {
            if(stock.getId() == company_id)
            {
                return stock;
            }
        }
        throw new IllegalArgumentException("Invalid status id: " + company_id);
    }
    public int getLatestPrice(Stock stock) {
        StringBuilder lastLine = new StringBuilder();
        try (RandomAccessFile file = new RandomAccessFile(stock.getPath(), "r")) {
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

    public void genarateSockValue(Stock stock) {
        try (FileWriter writer = new FileWriter(stock.getPath(), true)) {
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

    public void BuyStock(User user, Stock stock, int quantity) {
        int currentprice = getLatestPrice(stock);
        BigDecimal balance = user.getBalance();
        if (balance.compareTo(new BigDecimal(currentprice * quantity)) < 0) {
            System.out.println("Insufficient funds");
            return;
        }
        user.deductBalance(new BigDecimal(quantity * currentprice));
        userRepository.updateUser(user);
        transactionServices.addTransaction(user, stock, currentprice, quantity, true);
    }

    public void SellStock(User user, Stock stock, int quantity) {
        int currentprice = getLatestPrice(stock);
        BigDecimal balance = user.getBalance();
        Map<Stock, Integer> holdingStack = holdingStockbyuserID(user.getId());
        if (holdingStack.get(stock) < quantity) {
            System.out.println("Insufficient Stock");
            return;
        }
        user.addBalance(new BigDecimal(quantity * currentprice));
        userRepository.updateUser(user);
        transactionServices.addTransaction(user, stock, currentprice, quantity, false);
    }

    public Map<Stock, Integer> holdingStockbyuserID(int user_id) {
        Map<Stock, Integer> holdingStock = new HashMap<>();
        List<StockTransaction> transactions = transactionServices.getTransactionbyuserid(user_id);
        for (StockTransaction transaction : transactions) {
            Stock stock = getById(transaction.getStock_id());
            if (transaction.isBuy()) {
                holdingStock.merge(stock, transaction.getStock_quantity(), Integer::sum);
            } else {
                holdingStock.merge(stock, -transaction.getStock_quantity(), Integer::sum);
            }
        }
        return holdingStock;
    }
}
