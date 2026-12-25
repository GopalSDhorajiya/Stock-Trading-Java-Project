package src.Services.Impl;

import src.Repository.PortfolioRepository;
import src.Services.PortfolioService;

import java.util.Map;
import java.util.UUID;

public class PortfolioServiceImpl implements PortfolioService {

    private final PortfolioRepository portfolioRepository;
    public PortfolioServiceImpl(PortfolioRepository portfolioRepository) {
        this.portfolioRepository = portfolioRepository;
    }
    @Override
    public Map<UUID, Integer> getPortfolioByUserId(UUID userId) {
        return this.portfolioRepository.getPortfolioByUserId(userId);
    }

    @Override
    public void updatePortfolio(UUID userId, UUID stockId, int quantity) {
        portfolioRepository.updatePortfolio(userId, stockId, quantity);
    }
}
