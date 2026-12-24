package src;

import src.Repository.PortfolioRepository;
import src.Repository.StockRepository;
import src.Repository.TransactionRepository;
import src.Repository.UserRepository;
import src.Services.*;
import src.Services.Impl.*;
import src.StockEngine.StockEngine;

class Main {
    public static void main(String[] args) {


        final StockRepository stockRepository = new StockRepository();
        final UserRepository userRepository = new UserRepository();
        final TransactionRepository transactionRepository = new TransactionRepository();
        final PortfolioRepository portfolioRepository = new PortfolioRepository();
        final StockManagementService stockManagementService = new StockManagementServiceImpl(stockRepository);
        final TransactionServices transactionServices = new TransactionServicesImpl(transactionRepository);
        final PortfolioService portfolioService = new PortfolioServiceImpl(portfolioRepository);
        final UserServices userServices = new UserServicesImpl(userRepository);
        final StockOperationServices stockOperationServices = new StockOperationServicesImpl(userServices,transactionServices,stockManagementService,portfolioService);


        StockEngine stockEngine = new StockEngine(stockManagementService);
        TradingApplication tradingApplication = new TradingApplication(userServices, transactionServices,stockManagementService, stockOperationServices);

        stockEngine.start(); // Start gerating new price
        tradingApplication.startApplication(); // for user intraction


    }
}