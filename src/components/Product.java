package components;

public class Product{

    private final int productCode;
    private final int price;

    public Product(int productCode, int price) {
        this.productCode = productCode;
        this.price = price;
    }

    public int getPrice() {
        return this.price;
    }

    public int getProductCode() {
        return this.productCode;
    }
};