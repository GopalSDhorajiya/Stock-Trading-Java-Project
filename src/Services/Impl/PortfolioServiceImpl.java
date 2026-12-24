package src.Services.Impl;

import src.Repository.PortfolioRepository;
import src.Services.PortfolioService;

import java.util.Map;

public class PortfolioServiceImpl implements PortfolioService {

    private PortfolioRepository portfolioRepository;
    public PortfolioServiceImpl(PortfolioRepository portfolioRepository) {
        this.portfolioRepository = portfolioRepository;
    }
    @Override
    public Map<Integer, Integer> getPortfolioByUserId(int user_id) {
        return this.portfolioRepository.getPortfolioByUserId(user_id);
    }

    @Override
    public void updatePortfolio(int userId, int stockId, int quantity) {
        portfolioRepository.updatePortfolio(userId, stockId, quantity);
    }
}
