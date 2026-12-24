package src.Entity;

public class Stock {
    private final int id;
    private final String company_name;
    private final String category;
    private final String symbol;

    public Stock(final int id, final String company_name, final String category, final String symbol) {
        this.id = id;
        this.company_name = company_name;
        this.category = category;
        this.symbol = symbol;
    }
    public String getPath()
    {
        return "./data/" + this.company_name.toLowerCase() + "_stock_values.txt";
    }

    public int getId() {
        return this.id;
    }

    public String getCompany_name() {
        return this.company_name;
    }

    public String getCategory() {
        return this.category;
    }

    public String getSymbol() {
        return this.symbol;
    }
}
