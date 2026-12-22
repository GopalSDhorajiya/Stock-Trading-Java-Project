package src.Services;

import src.Enums.Company;

import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class StockServices {
    public int getLatestPrice(String name)  {
        StringBuilder lastLine = new StringBuilder();
        try (RandomAccessFile file = new RandomAccessFile(name,"r")){
            long pointer = file.length() - 2;

            while(pointer >= 0)
            {
                file.seek(pointer);
                int ch = file.read();
                if(ch == '\n' || ch == '\r')
                {
                    if(lastLine.length() > 0)break;
                }
                else
                {
                    lastLine.append((char) ch);
                }
                pointer--;
            }
        }
        catch (IOException ex)
        {
            System.out.println(ex.getMessage());
        }
        String stockEntry = lastLine.reverse().toString();
        String StockPrice = stockEntry.split(",")[0];
        return Integer.parseInt(StockPrice);
    }
    public void genarateSockValue(Company name) {
        try(FileWriter writer = new FileWriter(name.getPath(),true))
        {
            // Taking time
            LocalTime localTime = LocalTime.now();
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            String time = localTime.format(dateTimeFormatter);

            // genarate price
            Random rand = new Random();
            String stockPrice = rand.nextInt(10)+"";
            writer.write(stockPrice+"," +time+"\n");
        }
        catch (IOException e){
            System.out.println("error" + e);
        }
    }
    public void BuyStock(Company name,int quantity)
    {

    }

    public  void SellStock(Company name,int quantity)
    {

    }
}
