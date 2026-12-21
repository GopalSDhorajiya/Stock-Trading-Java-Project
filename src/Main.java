package src;

import src.Entity.User;
import src.Repository.UserRepository;
import src.Services.StockServices;
import src.Worker.GenarateStockvalue;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

class Main{
    public  static void main(String[] args) throws InterruptedException {
        TradingApplication tradingApplication = new TradingApplication();

        Thread t1 = new Thread(()->tradingApplication.startApplication());

        t1.start();

        GenarateStockvalue genarateStockvalueforTCS = new GenarateStockvalue("D:\\Company\\pirimid\\02Core-java\\Stock-Trading-Java-Project\\data\\tcs_stock_values.txt");
        GenarateStockvalue genarateStockvalueforReliance = new GenarateStockvalue("D:\\Company\\pirimid\\02Core-java\\Stock-Trading-Java-Project\\data\\reliance_stock_values.txt");
        GenarateStockvalue genarateStockvalueforInfosys = new GenarateStockvalue("D:\\Company\\pirimid\\02Core-java\\Stock-Trading-Java-Project\\data\\infosys_stock_values.txt");
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(3);

        scheduler.scheduleAtFixedRate(genarateStockvalueforTCS,0,1, TimeUnit.SECONDS);
        scheduler.scheduleAtFixedRate(genarateStockvalueforReliance,0,1, TimeUnit.SECONDS);
        scheduler.scheduleAtFixedRate(genarateStockvalueforInfosys,0,1, TimeUnit.SECONDS);


    }
}