package src.StockEngine;

import src.Entity.Stock;
import src.Services.StockManagementService;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class StockEngine {
    private final StockManagementService stockManagementService;
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(3);

    public StockEngine(final StockManagementService stockManagementService) {
        this.stockManagementService = stockManagementService;
    }

    public void start()
    {
        List<Stock> stocks = stockManagementService.getAllStocks();

        for (Stock stock : stocks) {
            scheduler.scheduleAtFixedRate(()->stockManagementService.generateStockPrice(stock), 0, 1, TimeUnit.SECONDS);
        }
    }
    public void close()
    {
        scheduler.shutdownNow();
    }

}
