package src.Services;

import src.Entity.Stock;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

// this service is for managing stock from comapny side
public interface StockManagementService {
    void addStock(Stock stock);
    boolean generateStockPrice(Stock stock);
    List<Stock> getAllStocks();
    BigDecimal getLatestPrice(Stock stock);
    Stock getById(UUID stock_id);
}
