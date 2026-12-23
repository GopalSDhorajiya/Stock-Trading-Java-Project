package src.Entity;

public class Stock {
    private int id;
    private String company_name;
    private String catoegory;
    private String symbol;

    public Stock(final int id, final String company_name, final String catoegory, final String symbol) {
        this.id = id;
        this.company_name = company_name;
        this.catoegory = catoegory;
        this.symbol = symbol;
    }
    public String getPath()
    {
        return "./data/" + this.company_name.toLowerCase() + "_stock_values.txt";
    }

    public int getId() {
        return this.id;
    }

    public void setId(final int id) {
        this.id = id;
    }

    public String getCompany_name() {
        return this.company_name;
    }

    public void setCompany_name(final String company_name) {
        this.company_name = company_name;
    }

    public String getCatoegory() {
        return this.catoegory;
    }

    public void setCatoegory(final String catoegory) {
        this.catoegory = catoegory;
    }

    public String getSymbol() {
        return this.symbol;
    }

    public void setSymbol(final String symbol) {
        this.symbol = symbol;
    }
}
