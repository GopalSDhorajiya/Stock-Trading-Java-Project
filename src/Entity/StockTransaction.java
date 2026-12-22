package src.Entity;

public class StockTransaction {
    int price;
    int company_id;
    int user_id;
    int stock_quantity;
    boolean isBuy;
    public StockTransaction( final int user_id, final int company_id, final int price, final int stock_quantity,final boolean isBuy ) {
        this.company_id = company_id;
        this.user_id = user_id;
        this.stock_quantity = stock_quantity;
        this.isBuy = isBuy;
        this.price = price;
    }

    public int getCompany_id() {
        return this.company_id;
    }

    public void setCompany_id(final int company_id) {
        this.company_id = company_id;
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

    public void setBuy(final boolean buy) {
        this.isBuy = buy;
    }

    @Override
    public String toString() {
        return "StockTransaction{" +
                "price=" + price +
                ", company_id=" + company_id +
                ", user_id=" + user_id +
                ", stock_quantity=" + stock_quantity +
                ", isBuy=" + isBuy +
                '}';
    }
}

