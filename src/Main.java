package src;

import src.Entity.Stock;
import src.Repository.PortfolioRepository;
import src.Repository.StockRepository;
import src.Repository.TransactionRepository;
import src.Repository.UserRepository;
import src.Services.*;
import src.Services.Impl.*;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

class Main {
    public static void main(String[] args) throws InterruptedException {


        StockRepository stockRepository = new StockRepository();
        UserRepository userRepository = new UserRepository();
        TransactionRepository transactionRepository = new TransactionRepository();
        PortfolioRepository portfolioRepository = new PortfolioRepository();
        StockManagementService stockManagementService = new StockManagementServiceImpl(stockRepository);
        TransactionServices transactionServices = new TransactionServicesImpl(transactionRepository);
        PortfolioService portfolioService = new PortfolioServiceImpl(portfolioRepository);
        UserServices userServices = new UserServicesImpl(userRepository);
        StockOprationServices stockOprationServices = new StockOprationServicesImpl(userServices,transactionServices,stockManagementService,portfolioService);

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(3);

        List<Stock> stocks = stockManagementService.getAllStocks();
        for (Stock stock : stocks) {
            scheduler.scheduleAtFixedRate(()->stockManagementService.generateStockPrice(stock), 0, 1, TimeUnit.SECONDS);
        }

        TradingApplication tradingApplication = new TradingApplication(userServices, transactionServices,stockManagementService,stockOprationServices);


        tradingApplication.startApplication();


    }
}