package src.Entity;

import java.math.BigDecimal;
import java.util.UUID;

public record StockTransaction(UUID userId, UUID stockId, BigDecimal price,int stockQuantity,StockTransactionType type) {
    
}

