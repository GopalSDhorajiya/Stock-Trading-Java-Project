package src.Services;

import src.Entity.Stock;
import src.Entity.User;

import java.util.List;
import java.util.Map;

// this service is for user side opration
public interface StockOprationServices {
    void buyStock(User user, Stock stock, int quantity);
    void sellStock(User user, Stock stock, int quantity);
    Map<Stock, Integer> holdingStockbyuserID(int user_id);

}
