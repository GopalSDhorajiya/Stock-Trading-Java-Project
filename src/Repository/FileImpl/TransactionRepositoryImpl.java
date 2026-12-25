package src.Repository.FileImpl;

import src.Entity.StockTransaction;
import src.Entity.StockTransactionType;
import src.Repository.TransactionRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class TransactionRepositoryImpl implements TransactionRepository {
    private final String path = "./data/transaction_history.txt";
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public void addTransaction(UUID userId, UUID stockId, BigDecimal price, int quantity, StockTransactionType type) {
        List<StockTransaction> transactions = new ArrayList<>();
        lock.writeLock().lock();
        try (FileWriter file = new FileWriter(path, true)) {
            String transactionEntry = String.valueOf(userId) + "," +
                    String.valueOf(stockId) + "," +
                    String.valueOf(price) + "," +
                    String.valueOf(quantity) + "," +
                    String.valueOf(type.name()) + "\n";
            file.write(transactionEntry);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            lock.writeLock().unlock();
        }
    }

    public List<StockTransaction> getByUserId(UUID userId) {
        List<StockTransaction> transactions = new ArrayList<>();
        lock.readLock().lock();
        try {
            List<String> lines = Files.readAllLines(Path.of(path));
            transactions = lines.stream().filter(s -> {
                String[] split = s.split(",");
                if (split[0].equals(String.valueOf(userId))) {
                    return true;
                }
                return false;
            }).map(s -> {
                String[] data = s.split(",");
                return new StockTransaction(UUID.fromString(data[0]), UUID.fromString(data[1]), new BigDecimal(data[2]), Integer.parseInt(data[3]), StockTransactionType.valueOf(data[4]));
            }).toList();
            return transactions;
        } catch (IOException e) {
           throw  new RuntimeException(e);
        } finally {
            lock.readLock().unlock();
        }
    }

}
