package assignment6;
import java.util.*;

public class ShoppingCart {

    private Map<String, CartItem> cart = new LinkedHashMap<>();

    public void addItem(Product p, int qty) {
        if(qty <= 0) {
            System.out.println("Invalid quantity");
            return;
        }

        if(p.getStock() < qty) {
            System.out.println("Not enough stock");
            return;
        }

        if(cart.containsKey(p.getId())) {
            CartItem item = cart.get(p.getId());
            item.setQty(item.getQty() + qty);
        } else {
            cart.put(p.getId(), new CartItem(p, qty));
        }

        p.setStock(p.getStock() - qty);
        System.out.println(p.getName() + " added");
    }

    public void removeItem(Product p, int qty) {
        if(qty <= 0) {
            System.out.println("Invalid quantity");
            return;
        }

        if(!cart.containsKey(p.getId())) {
            System.out.println("Not in cart");
            return;
        }

        CartItem item = cart.get(p.getId());

        if(qty >= item.getQty()) {
            cart.remove(p.getId());
            p.setStock(p.getStock() + item.getQty());
        } else {
            item.setQty(item.getQty() - qty);
            p.setStock(p.getStock() + qty);
        }

        System.out.println(p.getName() + " removed");
    }

    public void changeQuantity(Product p, int qty) {
        if(!cart.containsKey(p.getId())) {
            System.out.println("Not in cart");
            return;
        }

        CartItem item = cart.get(p.getId());
        int current = item.getQty();
        int diff = qty - current;

        if(p.getStock() < diff) {
            System.out.println("Out of stock");
            return;
        }

        item.setQty(qty);
        p.setStock(p.getStock() - diff);
    }

    public double totalAmount() {
        double sum = 0;

        for(CartItem c : cart.values()) {
            sum += c.getProduct().getPrice() * c.getQty();
        }

        return sum;
    }

    public double discount(double percent) {
        double total = totalAmount();

        if(percent < 0 || percent > 100) {
            return total;
        }

        return total - (percent / 100) * total;
    }

    public void showCart() {
        for(CartItem c : cart.values()) {
            System.out.println(
                c.getProduct().getName() +
                " | Qty: " + c.getQty() +
                " | Added: " + c.getTime()
            );
        }
    }

    public String saveCart() {
        StringBuilder sb = new StringBuilder("[");
        
        for(CartItem c : cart.values()) {
            sb.append("{\"id\":\"")
              .append(c.getProduct().getId())
              .append("\",\"qty\":")
              .append(c.getQty())
              .append("},");
        }

        if(cart.size() > 0) {
            sb.setLength(sb.length() - 1);
        }

        sb.append("]");
        return sb.toString();
    }
}
