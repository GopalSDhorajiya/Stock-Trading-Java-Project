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

    private final StockRepository stockRepository;
    private final Generator generator;
    public StockManagementServiceImpl(StockRepository stockRepository,Generator generator) {
        this.stockRepository = stockRepository;
        this.generator = generator;
    }

    @Override
    public void addStock(Stock stock) {
        stockRepository.addStock(stock);
    }

    @Override
    public boolean generateStockPrice(Stock stock) {
        Integer price = (Integer) generator.generate();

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
