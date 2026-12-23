package src.Services;

import src.Entity.Stock;
import src.Entity.StockTransaction;
import src.Entity.User;
import src.Enums.Company;

import java.util.List;

public interface TransactionServices {
    List<StockTransaction> getTransactionbyuserid(int user_id);
    void addTransaction(User user, Stock stock, int price, int quantity, boolean isBuy);
}
