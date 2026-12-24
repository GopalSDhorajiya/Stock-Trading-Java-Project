package src.Services;

import src.Entity.Stock;

import java.util.List;

public interface StockManagementService {
    void addStock(Stock stock);
    boolean generateStockPrice(Stock stock);
    List<Stock> getAllStocks();
    int getLatestPrice(Stock stock);
    Stock getById(int stock_id);
}
