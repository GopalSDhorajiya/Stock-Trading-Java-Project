package src.Services;

import java.util.Map;

public interface PortfolioService {
    Map<Integer,Integer> getPortfolioByUserId(int user_id);
    void updatePortfolio(int userId,int stockId,int quantity);
}
