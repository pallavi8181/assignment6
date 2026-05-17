package assignment6;

public class ShoppingCartDemo {

    public static void main(String[] args) {

        Product p1 = new Product("P1", "Kurkure", "Food", 20, 5);
        Product p2 = new Product("P2", "Butter", "Food", 100, 7);

        ShoppingCart cart = new ShoppingCart();

        cart.addItem(p1, 2);
        cart.addItem(p2, 1);

        cart.changeQuantity(p1, 3);

        cart.showCart();

        System.out.println("Total: " + cart.totalAmount());
        System.out.println("After Discount: " + cart.discount(10));

        System.out.println(cart.saveCart());
    }
}
