package assignment6;

import java.time.LocalDateTime;

public class CartItem {
    private Product product;
    private int qty;
    private LocalDateTime time;

    public CartItem(Product product, int qty) {
        this.product = product;
        this.qty = qty;
        this.time = LocalDateTime.now();
    }

    public Product getProduct() { return product; }
    public int getQty() { return qty; }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public LocalDateTime getTime() {
        return time;
    }
}
