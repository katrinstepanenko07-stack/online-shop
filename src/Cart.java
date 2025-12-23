import java.util.ArrayList;
import java.util.Iterator;
public class Cart {
    private final ArrayList<Product> products;

    public Cart() {
        this.products = new ArrayList<>();
    }
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Пусто");
        }
        products.add(product);
        System.out.println("Добавлен товар: " + product.getName());
    }
    public boolean removeProduct(String name) {
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                System.out.println("Удален товар: " + name);
                return true;
            }
        }
        System.out.println("Товар '" + name + "' не найден в корзине");
        return false;
    }
    public double getTotal() {
        double total = 0.0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }
    public void printCart() {
        System.out.println("\n=== Корзина ===");
        if (products.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }

        for (int i = 0; i < products.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, products.get(i));
        }

        System.out.printf("Итого: %.1f руб.%n", getTotal());
    }
    public int getProductCount() {
        return products.size();
    }
    public void clearCart() {
        products.clear();
        System.out.println("Корзина очищена");
    }
}