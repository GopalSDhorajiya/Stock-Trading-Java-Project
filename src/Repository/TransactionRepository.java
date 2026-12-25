package src.Repository;

import src.Entity.StockTransaction;
import src.Entity.StockTransactionType;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface TransactionRepository {
    void addTransaction(UUID userId, UUID stockId, BigDecimal price, int quantity, StockTransactionType type);
    List<StockTransaction> getByUserId(UUID userId);
}
