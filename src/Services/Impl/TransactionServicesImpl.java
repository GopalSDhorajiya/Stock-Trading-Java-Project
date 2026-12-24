package src.Services.Impl;

import src.Entity.Stock;
import src.Entity.StockTransaction;
import src.Entity.User;
import src.Repository.TransactionRepository;
import src.Services.TransactionServices;

import java.util.List;

public class TransactionServicesImpl implements TransactionServices {

    TransactionRepository transactionRepository;

    public TransactionServicesImpl(final TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public List<StockTransaction> getTransactionbyuserid(int user_id) {
        return transactionRepository.getByUserId(user_id);
    }

    @Override
    public void addTransaction(User user, Stock stock, int price, int quantity, boolean isBuy) {
        transactionRepository.addTransaction(user.getId(), stock.getId(), price, quantity, isBuy);

    }
}

