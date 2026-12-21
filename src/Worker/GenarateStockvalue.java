package src.Worker;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class GenarateStockvalue implements  Runnable{
    String name;
    public GenarateStockvalue(String name){
        this.name = name;
    }
    @Override
    public void run() {
        try(FileWriter writer = new FileWriter(name,true))
        {
            Random rand = new Random();
            String randomvalue = rand.nextInt(10)+"";
            writer.write(randomvalue+"\n");
        }
        catch (IOException e){
            System.out.println("error" + e);
        }
    }
}
