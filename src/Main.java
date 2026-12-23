package src;

import src.Entity.Stock;
import src.Entity.User;
import src.Enums.Company;
import src.Repository.UserRepository;
import src.Services.StockServices;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

class Main {
    public static void main(String[] args) throws InterruptedException {
        StockServices stockServices = new StockServices();
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(3);

        List<Stock> stocks = stockServices.getallStock();
//        for (Stock stock : stocks) {
//            scheduler.scheduleAtFixedRate(()->stockServices.genarateSockValue(stock), 0, 1, TimeUnit.SECONDS);
//        }

        TradingApplication tradingApplication = new TradingApplication();
        tradingApplication.startApplication();


    }
}