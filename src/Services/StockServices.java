package src.Services;

import src.Entity.Stock;
import src.Entity.User;

import java.util.List;
import java.util.Map;

public interface StockServices {
    List<Stock> getallStock();
    Stock getById(int company_id);
    int getLatestPrice(Stock stock);
    void genarateSockValue(Stock stock);
    void BuyStock(User user, Stock stock, int quantity);
    void SellStock(User user, Stock stock, int quantity);
    Map<Stock, Integer> holdingStockbyuserID(int user_id);

}
