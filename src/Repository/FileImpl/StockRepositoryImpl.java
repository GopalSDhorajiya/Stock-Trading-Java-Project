package src.Repository.FileImpl;

import src.Entity.Stock;
import src.Repository.StockRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class StockRepositoryImpl implements StockRepository {
    private List<Stock> stocks = Arrays.asList(new Stock(UUID.fromString("67dd6141-dc63-4410-9ae1-2ef08f433784"), "tcs", "Energy", "TCS")
            , new Stock(UUID.fromString("bb8feed6-abac-4f73-8c04-8b06a6667d0e"), "reliance", "Power", "RELIENCE")
            , new Stock(UUID.fromString("c1af18b3-5953-4673-9499-d9e341a1bca3"), "infosys", "It", "INFOSYS"));
    private final ConcurrentHashMap<UUID, ReadWriteLock> stockLocks = new ConcurrentHashMap<>();
    private ReadWriteLock getLock(UUID stockId) {
        return stockLocks.computeIfAbsent(stockId,id -> new ReentrantReadWriteLock());
    }
    public boolean addStockValue(Stock stock, Integer value) {
        ReadWriteLock lock = getLock(stock.id());
        lock.writeLock().lock();
        try (FileWriter writer = new FileWriter(stock.getPath(), true)) {

            // Taking time
            LocalTime localTime = LocalTime.now();
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            String time = localTime.format(dateTimeFormatter);

            String stockPrice = Integer.toString(value);
            writer.write(stockPrice + "," + time + "\n");
        } catch (IOException e) {
            System.out.println("error" + e);
            return false;
        }
        finally {
            lock.writeLock().unlock();
        }
        return true;
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public List<Stock> getAll()
    {
        return  List.copyOf(stocks);
    }

    public BigDecimal fetchLatestPrice(Stock stock) {
        ReadWriteLock lock = getLock(stock.id());
        StringBuilder lastLine = new StringBuilder();
        lock.readLock().lock();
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
            String stockEntry = lastLine.reverse().toString();
            String StockPrice = stockEntry.split(",")[0];
            return new BigDecimal(StockPrice);
        } catch (IOException ex) {
            throw new RuntimeException("Failed to read price for " + stock.companyName(), ex);
        }
        finally {
            lock.readLock().unlock();
        }
    }

    public Stock getById(UUID stockId) {
        return stocks.stream().filter(stock -> stock.id().equals(stockId)).findFirst().orElse(null);
    }
}
