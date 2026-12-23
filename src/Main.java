package src;

import src.Entity.Stock;
import src.Services.StockServicesImpl;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

class Main {
    public static void main(String[] args) throws InterruptedException {
        StockServicesImpl stockServicesImpl = new StockServicesImpl();
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(3);

        List<Stock> stocks = stockServicesImpl.getallStock();
//        for (Stock stock : stocks) {
//            scheduler.scheduleAtFixedRate(()->stockServices.genarateSockValue(stock), 0, 1, TimeUnit.SECONDS);
//        }

        TradingApplication tradingApplication = new TradingApplication();
        tradingApplication.startApplication();


    }
}