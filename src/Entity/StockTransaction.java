package src.Entity;

public class StockTransaction {
    private int price;
    private int stock_id;
    private int user_id;
    private int stock_quantity;
    private boolean isBuy;

    public StockTransaction(final int user_id, final int stock_id, final int price, final int stock_quantity, final boolean isBuy) {
        this.stock_id = stock_id;
        this.user_id = user_id;
        this.stock_quantity = stock_quantity;
        this.isBuy = isBuy;
        this.price = price;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(final int price) {
        this.price = price;
    }

    public int getUser_id() {
        return this.user_id;
    }

    public void setUser_id(final int user_id) {
        this.user_id = user_id;
    }

    public int getStock_quantity() {
        return this.stock_quantity;
    }

    public void setStock_quantity(final int stock_quantity) {
        this.stock_quantity = stock_quantity;
    }

    public boolean isBuy() {
        return this.isBuy;
    }

    public int getStock_id() {
        return this.stock_id;
    }

    public void setBuy(final boolean buy) {
        this.isBuy = buy;
    }

    public void setStock_id(final int stock_id) {
        this.stock_id = stock_id;
    }

    @Override
    public String toString() {
        return "StockTransaction{" +
                "price=" + price +
                ", stock_id=" + stock_id +
                ", user_id=" + user_id +
                ", stock_quantity=" + stock_quantity +
                ", isBuy=" + isBuy +
                '}';
    }
}

