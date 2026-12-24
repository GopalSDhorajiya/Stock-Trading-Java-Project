package src.Services.Impl;

import src.Entity.Stock;
import src.StockEngine.Generator.Generator;
import src.StockEngine.Generator.StockPriceGenerator;
import src.Repository.StockRepository;
import src.Services.StockManagementService;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class StockManagementServiceImpl implements StockManagementService {

    private StockRepository stockRepository;

    public StockManagementServiceImpl(final StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    @Override
    public void addStock(Stock stock) {
        stockRepository.addStock(stock);
    }

    @Override
    public boolean generateStockPrice(Stock stock) {

        Generator<Integer> generator = new StockPriceGenerator();
        Integer price = generator.generate();

        return stockRepository.addStockValue(stock, price);
    }

    @Override
    public List<Stock> getAllStocks() {
        return stockRepository.getAll();
    }

    @Override
    public BigDecimal getLatestPrice(Stock stock) {
        return stockRepository.fetchLatestPrice(stock);
    }

    @Override
    public Stock getById(UUID stockId) {
        return stockRepository.getById(stockId);
    }
}
