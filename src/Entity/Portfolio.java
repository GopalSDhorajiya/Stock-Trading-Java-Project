package src.Entity;

public class Portfolio {
    private int userId;
    private int stockId;
    private int quantity;

    public Portfolio(final int userId, final int stockId, final int quantity) {
        this.userId = userId;
        this.stockId = stockId;
        this.quantity = quantity;
    }

    public int getUserId() {
        return this.userId;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public int getStockId() {
        return this.stockId;
    }

    public void setQuantity(final int quantity) {
        this.quantity = quantity;
    }
    public static Portfolio FromString(String line)
    {
        String[] data = line.split(",");
        return  new Portfolio(Integer.parseInt(data[0]),Integer.parseInt(data[1]),Integer.parseInt(data[2]));
    }
}
