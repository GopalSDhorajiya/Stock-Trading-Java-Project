package src.Entity;

import java.util.UUID;

public class Portfolio {
    private UUID userId;
    private UUID stockId;
    private int quantity;

    public Portfolio(final UUID userId, final UUID stockId, int quantity) {
        this.userId = userId;
        this.stockId = stockId;
        this.quantity = quantity;
    }

    public UUID getUserId() {
        return this.userId;
    }

    public UUID getStockId() {
        return this.stockId;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(final int quantity) {
        this.quantity = quantity;
    }
    public static Portfolio fromString(String line)
    {
        String[] data = line.split(",");
        return  new Portfolio(UUID.fromString(data[0]),UUID.fromString(data[1]),Integer.parseInt(data[2]));
    }
}
