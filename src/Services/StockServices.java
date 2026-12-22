package src.Services;

import java.io.IOException;
import java.io.RandomAccessFile;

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
}
