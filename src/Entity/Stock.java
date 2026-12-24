package src.Entity;

import java.util.UUID;

public record Stock(UUID id,String companyName,String category,String symbol) {

    public String getPath()
    {
        return "./data/" + this.companyName.toLowerCase() + "_stock_values.txt";
    }
}
