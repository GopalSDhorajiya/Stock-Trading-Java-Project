package src.Services;

import src.Entity.Stock;
import src.Entity.StockTransaction;
import src.Entity.StockTransactionType;
import src.Entity.User;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface TransactionServices {
    List<StockTransaction> getTransactionbyuserid(UUID userId);
    void addTransaction(User user, Stock stock, BigDecimal price, int quantity, StockTransactionType type);
}
