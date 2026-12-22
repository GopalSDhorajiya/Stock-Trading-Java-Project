package src.Worker;

import javax.swing.text.DateFormatter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class GenarateStockvalue implements  Runnable{
    String name;
    public GenarateStockvalue(String name){
        this.name = name;
    }
    @Override
    public void run() {
        try(FileWriter writer = new FileWriter(name,true))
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
}
