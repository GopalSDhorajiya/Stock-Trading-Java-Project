package src.Services.Impl;

import src.Entity.Stock;
import src.Entity.User;
import src.Services.*;

import java.math.BigDecimal;
import java.util.*;

public class StockOprationServicesImpl implements StockOprationServices {
    private TransactionServices transactionServices;
    private UserServices userServices;
    private StockManagementService stockManagementService;
    private PortfolioService portfolioService;

    public StockOprationServicesImpl(final UserServices userServices, final TransactionServices transactionServices, final StockManagementService stockManagementService,final PortfolioService portfolioService) {
        this.userServices = userServices;
        this.transactionServices = transactionServices;
        this.stockManagementService = stockManagementService;
        this.portfolioService = portfolioService;
    }

    public void buyStock(User user, Stock stock, int quantity) {
        int currentprice = stockManagementService.getLatestPrice(stock);
        BigDecimal balance = user.getBalance();
        Map<Stock, Integer> holdingStack = holdingStockbyuserID(user.getId());
        if (balance.compareTo(new BigDecimal(currentprice * quantity)) < 0) {
            System.out.println("Insufficient funds");
            return;
        }
        portfolioService.updatePortfolio(user.getId(), stock.getId(), quantity+holdingStack.getOrDefault(stock,0));
        userServices.deductAmmount(user,new BigDecimal(currentprice * quantity));
        transactionServices.addTransaction(user, stock, currentprice, quantity, true);
    }

    public void sellStock(User user, Stock stock, int quantity) {
        int currentprice = stockManagementService.getLatestPrice(stock);
        BigDecimal balance = user.getBalance();
        Map<Stock, Integer> holdingStack = holdingStockbyuserID(user.getId());
        if (holdingStack.getOrDefault(stock,0) < quantity) {
            System.out.println("Insufficient Stock");
            return;
        }
        portfolioService.updatePortfolio(user.getId(), stock.getId(), holdingStack.get(stock)-quantity);
        userServices.addAmmount(user,new BigDecimal(currentprice * quantity));
        transactionServices.addTransaction(user, stock, currentprice, quantity, false);
    }

    public Map<Stock, Integer> holdingStockbyuserID(int user_id) {
        Map<Stock, Integer> holdingStock = new HashMap<>();
        Map<Integer,Integer> portfolio = portfolioService.getPortfolioByUserId(user_id);
        for (Map.Entry<Integer,Integer> entry: portfolio.entrySet())
        {
            holdingStock.put(stockManagementService.getById(entry.getKey()), entry.getValue());
        }
        return holdingStock;
    }
}
