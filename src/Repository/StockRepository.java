package src.Repository;

import src.Entity.Stock;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface StockRepository {
    boolean addStockValue(Stock stock, Integer value);
    void addStock(Stock stock);
    List<Stock> getAll();
    BigDecimal fetchLatestPrice(Stock stock);
    Stock getById(UUID stockId);
}
