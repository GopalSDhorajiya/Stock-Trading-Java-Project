package src.Services;

import src.Entity.Stock;
import src.Entity.StockTransaction;
import src.Entity.User;
import src.Enums.Company;
import src.Repository.TransactionRepository;
import src.Repository.UserRepository;

import java.util.List;

public class TransactionServicesImpl implements TransactionServices {

    UserRepository userRepository = new UserRepository();
    TransactionRepository transactionRepository = new TransactionRepository();


    @Override
    public List<StockTransaction> getTransactionbyuserid(int user_id) {
        return transactionRepository.getByUserId(user_id);
    }

    @Override
    public void addTransaction(User user, Stock stock, int price, int quantity, boolean isBuy) {
        transactionRepository.addTransaction(user.getId(), stock.getId(), price, quantity, isBuy);

    }
}

