import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // для ввода
        Scanner scanner = new Scanner(System.in);
        Cart cart = new Cart();
        Product laptop = new Product("Ноутбук", 75000.0);
        Product mouse = new Product("Мышка", 1500.0);
        Product keyboard = new Product("Клавиатура", 3000.0);
        Product headphones = new Product("Наушники", 4500.0);
        Product monitor = new Product("Монитор", 25000.0);
        System.out.println("=== ДЕМОНСТРАЦИЯ РАБОТЫ КОРЗИНЫ ===\n");
        // Добавление товаров
        System.out.println("1. Добавляем товары в корзину:");
        cart.addProduct(laptop);
        cart.addProduct(mouse);
        cart.addProduct(keyboard);
        cart.addProduct(headphones);
        // Показываем корзину
        cart.printCart();
        //Удаление товара
        System.out.println("\n2. Удаляем товар 'Мышка':");
        cart.removeProduct("Мышка");
        cart.printCart();
        //Добавление еще одного товара
        System.out.println("\n3. Добавляем монитор:");
        cart.addProduct(monitor);
        cart.printCart();
        // Попытка удалить несуществующий товар
        System.out.println("\n4. Пробуем удалить несуществующий товар 'Планшет':");
        cart.removeProduct("Планшет");
        cart.printCart();
        //Итоговая информация
        System.out.println("\n=== ИТОГИ ===");
        System.out.printf("Количество товаров в корзине: %d%n", cart.getProductCount());
        System.out.printf("Общая сумма заказа: %.1f руб.%n", cart.getTotal());

        // Интерактивный режим
        System.out.println("\n=== ИНТЕРАКТИВНЫЙ РЕЖИМ ===");
        interactiveMode(cart, scanner);

        scanner.close();
    }

    /**
     * Интерактивный режим работы с корзиной.
     */
    private static void interactiveMode(Cart cart, Scanner scanner) {
        boolean running = true;
        System.out.println("\nДоступные команды:");
        System.out.println("1 - Показать корзину");
        System.out.println("2 - Добавить товар");
        System.out.println("3 - Удалить товар");
        System.out.println("4 - Очистить корзину");
        System.out.println("5 - Выход");
        while (running) {
            System.out.print("\nВведите номер команды: ");
            String command = scanner.nextLine().trim();
            switch (command) {
                case "1":
                    cart.printCart();
                    break;
                case "2":
                    System.out.print("Введите название товара: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Введите цену товара: ");
                    try {
                        double price = Double.parseDouble(scanner.nextLine().trim());
                        Product newProduct = new Product(name, price);
                        cart.addProduct(newProduct);
                    } catch (NumberFormatException e) {
                        System.out.println("Ошибка: некорректная цена");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case "3":
                    System.out.print("Введите название товара для удаления: ");
                    String productToRemove = scanner.nextLine().trim();
                    cart.removeProduct(productToRemove);
                    break;
                case "4":
                    cart.clearCart();
                    break;
                case "5":
                    running = false;
                    System.out.println("Выход из программы");
                    break;
                default:
                    System.out.println("Такой команды нет(");
            }
        }
    }
}
