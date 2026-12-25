package src.Services.Impl;

import src.Entity.Stock;
import src.Entity.StockTransaction;
import src.Entity.StockTransactionType;
import src.Entity.User;
import src.Repository.TransactionRepository;
import src.Services.TransactionServices;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class TransactionServicesImpl implements TransactionServices {

    private final TransactionRepository transactionRepository;

    public TransactionServicesImpl(final TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public List<StockTransaction> getTransactionbyuserid(UUID userId) {
        return transactionRepository.getByUserId(userId);
    }

    @Override
    public void addTransaction(User user, Stock stock, BigDecimal price, int quantity, StockTransactionType type) {
        transactionRepository.addTransaction(user.getId(), stock.id(), price, quantity, type);

    }
}

