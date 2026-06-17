package components;

public class InventorySlot {
    private Product product;
    private int quantity;
    private final int shelfId;

    public InventorySlot(int slot) {
        this.shelfId = slot;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return this.product;
    }

    public int getShelfId() {
        return this.shelfId;
    }

    public boolean isEmpty() {
        return quantity>0;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int number) {
        this.quantity = number;
    }
}