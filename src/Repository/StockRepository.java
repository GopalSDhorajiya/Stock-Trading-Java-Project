package src.Repository;

import src.Entity.Stock;

import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class StockRepository {
    private List<Stock> stocks = Arrays.asList(new Stock(1, "tcs", "Energy", "TCS")
            , new Stock(2, "reliance", "Power", "RELIENCE")
            , new Stock(3, "infosys", "It", "INFOSYS"));

    public boolean addStockValue(Stock stock, Integer value) {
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
        return true;
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public List<Stock> getAll()
    {
        return  stocks;
    }


    public int fetchLatestPrice(Stock stock) {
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

    public Stock getById(int stock_id) {
        return stocks.stream().filter(stock -> stock.getId() == stock_id).findFirst().orElse(null);
    }
}
