package src;

import src.Entity.Stock;
import src.Repository.PortfolioRepository;
import src.Repository.StockRepository;
import src.Repository.TransactionRepository;
import src.Repository.UserRepository;
import src.Services.*;
import src.Services.Impl.*;
import src.StockEngine.StockEngine;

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


        StockEngine stockEngine = new StockEngine(stockManagementService);
        TradingApplication tradingApplication = new TradingApplication(userServices, transactionServices,stockManagementService,stockOprationServices);

        stockEngine.start(); // Start gerating new price
        tradingApplication.startApplication(); // for user intraction


    }
}