package src.Services.Impl;

import src.Entity.Stock;
import src.Entity.StockTransactionType;
import src.Entity.User;
import src.Services.*;

import java.math.BigDecimal;
import java.util.*;

public class StockOperationServicesImpl implements StockOperationServices {
    private TransactionServices transactionServices;
    private UserServices userServices;
    private StockManagementService stockManagementService;
    private PortfolioService portfolioService;

    public StockOperationServicesImpl(final UserServices userServices, final TransactionServices transactionServices, final StockManagementService stockManagementService, final PortfolioService portfolioService) {
        this.userServices = userServices;
        this.transactionServices = transactionServices;
        this.stockManagementService = stockManagementService;
        this.portfolioService = portfolioService;
    }

    public void buyStock(User user, Stock stock, int quantity) {
        BigDecimal quantityInBigDecimal = new BigDecimal(quantity);
        BigDecimal currentPriceOfStock = stockManagementService.getLatestPrice(stock);
        BigDecimal balance = user.getBalance();
        Map<Stock, Integer> holdingStack = getStockHoldingByUserID(user.getId());
        if (balance.compareTo(currentPriceOfStock.multiply(quantityInBigDecimal)) < 0) {
            System.out.println("Insufficient funds");
            return;
        }
        portfolioService.updatePortfolio(user.getId(), stock.id(), quantity+holdingStack.getOrDefault(stock,0));
        userServices.deductAmmount(user,currentPriceOfStock.multiply(quantityInBigDecimal));
        transactionServices.addTransaction(user, stock, currentPriceOfStock, quantity, StockTransactionType.BUY);
    }

    public void sellStock(User user, Stock stock, int quantity) {
        BigDecimal quantityInBigDecimal = new BigDecimal(quantity);
        BigDecimal currentPriceOfStock = stockManagementService.getLatestPrice(stock);
        BigDecimal balance = user.getBalance();
        Map<Stock, Integer> holdingStack = getStockHoldingByUserID(user.getId());
        if (holdingStack.getOrDefault(stock,0) < quantity) {
            System.out.println("Insufficient Stock");
            return;
        }
        portfolioService.updatePortfolio(user.getId(), stock.id(), holdingStack.get(stock)-quantity);
        userServices.addAmmount(user,currentPriceOfStock.multiply(quantityInBigDecimal));
        transactionServices.addTransaction(user, stock, currentPriceOfStock, quantity, StockTransactionType.SELL);
    }

    public Map<Stock, Integer> getStockHoldingByUserID(UUID userId) {
        Map<Stock, Integer> holdingStock = new HashMap<>();
        Map<UUID,Integer> portfolio = portfolioService.getPortfolioByUserId(userId);
        for (Map.Entry<UUID,Integer> entry: portfolio.entrySet())
        {
            holdingStock.put(stockManagementService.getById(entry.getKey()), entry.getValue());
        }
        return holdingStock;
    }
}
