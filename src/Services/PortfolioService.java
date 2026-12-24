package src.Services;

import java.util.Map;
import java.util.UUID;

public interface PortfolioService {
    Map<UUID,Integer> getPortfolioByUserId(UUID userId);
    void updatePortfolio(UUID userId,UUID stockId,int quantity);
}
