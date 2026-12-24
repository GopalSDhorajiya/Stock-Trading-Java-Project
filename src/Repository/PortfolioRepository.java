package src.Repository;

import src.Entity.Portfolio;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class PortfolioRepository {
    private final String path = "./data/portfolio.txt";
    public Map<Integer,Integer> getPortfolioByUserId(int user_id)
    {
        Map<Integer,Integer> portfolio = new HashMap<>();
        try
        {
            List<String> lines = Files.readAllLines(Path.of(path));
            portfolio = lines.stream().map(s -> Portfolio.FromString(s))
                    .filter(s -> s.getUserId() == user_id)
                    .collect(Collectors.toMap(Portfolio::getStockId,Portfolio::getQuantity));
        }
        catch (IOException e)
        {
            throw  new RuntimeException(e);
        }
        return portfolio;
    }

    public void updatePortfolio(int userId,int stockId,int quantity)
    {
        try
        {
            List<String> lines = Files.readAllLines(Path.of(path));
            for (int i=0;i<lines.size();i++)
            {
                String[] data = lines.get(i).split(",");
                if(userId == Integer.parseInt(data[0]) && stockId == Integer.parseInt(data[1]))
                {
                    data[2] = String.valueOf(quantity);
                    lines.set(i,String.join(",",data));
                    Files.write(Path.of(path),lines);
                    return;
                }
            }
            String line = new String(userId+","+stockId+","+quantity+"\n");
            FileWriter file = new FileWriter(path,true);
            file.write(line);
            file.close();
        }
        catch (IOException e)
        {
            throw  new RuntimeException(e);
        }
    }

}
