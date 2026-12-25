package src.Config;

import src.Repository.FileImpl.PortfolioRepositoryImpl;
import src.Repository.FileImpl.StockRepositoryImpl;
import src.Repository.FileImpl.TransactionRepositoryImpl;
import src.Repository.FileImpl.UserRepositoryImpl;
import src.Repository.PortfolioRepository;
import src.Repository.StockRepository;
import src.Repository.TransactionRepository;
import src.Repository.UserRepository;
import src.Services.*;
import src.Services.Impl.*;
import src.StockEngine.Generator.Generator;
import src.StockEngine.Generator.StockPriceGenerator;
import src.StockEngine.StockEngine;
import src.TradingApplication;

public final class AppConfig {
    private final Generator generator;
    private final StockRepository stockRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;
    private final PortfolioRepository portfolioRepository;
    private final PortfolioService portfolioService;
    private final TransactionServices transactionServices;
    private final UserServices userServices;
    private final StockManagementService stockManagementService;
    private final StockOperationServices stockOperationServices;
    private final StockEngine stockEngine;
    private final TradingApplication tradingApplication;


    public AppConfig() {
        generator = new StockPriceGenerator();
        stockRepository = new StockRepositoryImpl();
        userRepository = new UserRepositoryImpl();
        transactionRepository = new TransactionRepositoryImpl();
        portfolioRepository = new PortfolioRepositoryImpl();
        stockManagementService = new StockManagementServiceImpl(stockRepository, generator);
        transactionServices = new TransactionServicesImpl(transactionRepository);
        portfolioService = new PortfolioServiceImpl(portfolioRepository);
        userServices = new UserServicesImpl(userRepository);
        stockOperationServices = new StockOperationServicesImpl(userServices, transactionServices, stockManagementService, portfolioService);
        tradingApplication = new TradingApplication(userServices, transactionServices, stockManagementService, stockOperationServices);
        stockEngine = new StockEngine(stockManagementService);
    }

    public TradingApplication getTradingApplication() {
        return this.tradingApplication;
    }

    public StockEngine getStockEngine() {
        return this.stockEngine;
    }
}
