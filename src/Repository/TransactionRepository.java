package src.Repository;

import src.Entity.StockTransaction;
import src.Services.StockServices;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;

public class TransactionRepository {
    private String path = "./data/transaction_history.txt";
    public void addTransaction(int user_id,int company_id,int price, int quantity, boolean isBuy)
    {
        List<StockTransaction> transactions = new ArrayList<>();
        try(FileWriter file = new FileWriter(path,true))
        {
            String transactionEntry = String.valueOf(user_id) + "," +
                    String.valueOf(company_id) + "," +
                    String.valueOf(price) + "," +
                    String.valueOf(quantity) + "," +
                    String.valueOf(isBuy);
            file.write(transactionEntry);
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public List<StockTransaction> getByUserId(int user_id)
    {
        List<StockTransaction> transactions = new ArrayList<>();
        try{
            List<String> lines = Files.readAllLines(Path.of(path));
            transactions = lines.stream().filter(s->{
                String[] split = s.split(",");
                if(split[0].equals(String.valueOf(user_id)))
                {
                    return true;
                }
                return false;
            }).map(s->{
                String[] data = s.split(",");
                return new StockTransaction(Integer.parseInt(data[0]),Integer.parseInt(data[1]),Integer.parseInt(data[2]),Integer.parseInt(data[3]),Boolean.parseBoolean(data[4]));
            }).toList();

        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
        return  transactions;
    }

}
