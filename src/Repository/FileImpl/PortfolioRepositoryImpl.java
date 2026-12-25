package src.Repository.FileImpl;

import src.Entity.Portfolio;
import src.Repository.PortfolioRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

public class PortfolioRepositoryImpl implements PortfolioRepository {
    private final String path = "./data/portfolio.txt";
    public Map<UUID,Integer> getPortfolioByUserId(UUID userId)
    {
        try
        {
            return Files.readAllLines(Path.of(path))
                    .stream()
                    .map(s -> Portfolio.fromString(s))
                    .filter(s -> s.getUserId().equals(userId))
                    .collect(Collectors.toMap(
                            Portfolio::getStockId,
                            Portfolio::getQuantity
                    ));
        }
        catch (IOException e)
        {
            throw  new RuntimeException(e);
        }
    }

    public void updatePortfolio(UUID userId, UUID stockId, int quantity)
    {
        try
        {
            List<String> lines = Files.readAllLines(Path.of(path));
            for (int i=0;i<lines.size();i++)
            {
                String[] data = lines.get(i).split(",");
                if(userId.equals(UUID.fromString(data[0])) && stockId.equals(UUID.fromString(data[1])))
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
