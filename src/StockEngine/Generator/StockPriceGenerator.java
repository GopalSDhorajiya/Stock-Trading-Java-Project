package src.StockEngine.Generator;

import java.util.Random;

public class StockPriceGenerator implements Generator<Integer>{
    @Override
    public Integer generate() {

        // Logic of price generation
        return new Random().nextInt(90,100);
    }
}
