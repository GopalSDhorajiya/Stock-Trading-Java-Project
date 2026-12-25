package src.Services.Impl;

import src.Entity.Stock;
import src.Entity.StockTransactionType;
import src.Entity.User;
import src.Exception.InSufficientStockException;
import src.Exception.InSufficientFundException;
import src.Services.*;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.Map;
import java.util.HashMap;

public class StockOperationServicesImpl implements StockOperationServices {
    private final TransactionServices transactionServices;
    private final UserServices userServices;
    private final StockManagementService stockManagementService;
    private final PortfolioService portfolioService;

    public StockOperationServicesImpl(final UserServices userServices, final TransactionServices transactionServices, final StockManagementService stockManagementService, final PortfolioService portfolioService) {
        this.userServices = userServices;
        this.transactionServices = transactionServices;
        this.stockManagementService = stockManagementService;
        this.portfolioService = portfolioService;
    }

    public boolean buyStock(User user, Stock stock, int quantity) {
        BigDecimal quantityInBigDecimal = new BigDecimal(quantity);
        BigDecimal currentPriceOfStock = stockManagementService.getLatestPrice(stock);
        BigDecimal balance = user.getBalance();
        Map<Stock, Integer> holdingStack = getStockHoldingByUserID(user.getId());
        if (balance.compareTo(currentPriceOfStock.multiply(quantityInBigDecimal)) < 0) {
            throw new InSufficientFundException("Fund is insufficient");
        }
        portfolioService.updatePortfolio(user.getId(), stock.id(), quantity+holdingStack.getOrDefault(stock,0));
        userServices.deductAmmount(user,currentPriceOfStock.multiply(quantityInBigDecimal));
        transactionServices.addTransaction(user, stock, currentPriceOfStock, quantity, StockTransactionType.BUY);
        return true;
    }

    public boolean sellStock(User user, Stock stock, int quantity) {
        BigDecimal quantityInBigDecimal = new BigDecimal(quantity);
        BigDecimal currentPriceOfStock = stockManagementService.getLatestPrice(stock);
        BigDecimal balance = user.getBalance();
        Map<Stock, Integer> holdingStack = getStockHoldingByUserID(user.getId());
        if (holdingStack.getOrDefault(stock,0) < quantity) {
            throw new InSufficientStockException("Insufficient Stock");
        }
        portfolioService.updatePortfolio(user.getId(), stock.id(), holdingStack.get(stock)-quantity);
        userServices.addAmmount(user,currentPriceOfStock.multiply(quantityInBigDecimal));
        transactionServices.addTransaction(user, stock, currentPriceOfStock, quantity, StockTransactionType.SELL);
        return true;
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
