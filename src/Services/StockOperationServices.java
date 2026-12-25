package src.Services;

import src.Entity.Stock;
import src.Entity.User;

import java.util.Map;
import java.util.UUID;

// this service is for user side opration
public interface StockOperationServices {
    void buyStock(User user, Stock stock, int quantity);
    void sellStock(User user, Stock stock, int quantity);
    Map<Stock, Integer> getStockHoldingByUserID(UUID userId);

}
