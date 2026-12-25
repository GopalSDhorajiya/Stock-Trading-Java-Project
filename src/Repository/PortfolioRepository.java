package src.Repository;

import java.util.Map;
import java.util.UUID;


public interface PortfolioRepository {
    Map<UUID,Integer> getPortfolioByUserId(UUID userId);
    void updatePortfolio(UUID userId, UUID stockId, int quantity);
}
