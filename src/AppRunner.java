import model.*;
import enums.ActionLetter;
import util.UniversalArray;
import util.UniversalArrayImpl;

import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();
    private final MoneyAcceptor moneyAcceptor;
    private static boolean isExit = false;

    private AppRunner(MoneyAcceptor moneyAcceptor) {
        this.moneyAcceptor = moneyAcceptor;

        products.addAll(new Product[]{
                new Water(ActionLetter.B, 20),
                new CocaCola(ActionLetter.C, 50),
                new Soda(ActionLetter.D, 30),
                new Snickers(ActionLetter.E, 80),
                new Mars(ActionLetter.F, 80),
                new Pistachios(ActionLetter.G, 130)
        });
    }

    public static void run() {
        MoneyAcceptor coinAcceptor = new CoinAcceptor(0);
        AppRunner app = new AppRunner(coinAcceptor);
        while (!isExit) {
            app.startSimulation();
        }
    }

    private void startSimulation() {
        System.out.println("В автомате доступны:");
        showProducts(products);

        System.out.println("Монет на сумму: " + moneyAcceptor.getAmount());

        UniversalArray<Product> allowedProducts = getAllowedProducts();
        showActions(allowedProducts);

        String action = fromConsole();
        handleAction(action, allowedProducts);
    }

    private UniversalArray<Product> getAllowedProducts() {
        UniversalArray<Product> allowedProducts = new UniversalArrayImpl<>();
        for (int i = 0; i < products.size(); i++) {
            if (moneyAcceptor.canAfford(products.get(i).getPrice())) {
                allowedProducts.add(products.get(i));
            }
        }
        return allowedProducts;
    }

    private void handleAction(String action, UniversalArray<Product> allowedProducts) {
        if ("a".equalsIgnoreCase(action)) {
            System.out.println("Введите сумму для пополнения: ");
            int amount = Integer.parseInt(fromConsole());
            moneyAcceptor.addAmount(amount);
            System.out.println("Баланс пополнен на " + amount + " монет.");
        } else if ("h".equalsIgnoreCase(action)) {
            isExit = true;
        } else {
            for (int i = 0; i < allowedProducts.size(); i++) {
                Product product = allowedProducts.get(i);
                if (product.getActionLetter().getValue().equalsIgnoreCase(action)) {
                    if (moneyAcceptor.canAfford(product.getPrice())) {
                        moneyAcceptor.deductAmount(product.getPrice());
                        System.out.println("Вы купили " + product.getName());
                    } else {
                        System.out.println("Недостаточно средств для покупки " + product.getName());
                    }
                    return;
                }
            }
            System.out.println("Неверное действие. Попробуйте снова.");
        }
    }

    private void showActions(UniversalArray<Product> products) {
        System.out.println(" a - Пополнить баланс");
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            System.out.println(String.format(" %s - %s", product.getActionLetter().getValue(), product.getName()));
        }
        System.out.println(" h - Выйти");
    }

    private String fromConsole() {
        return new Scanner(System.in).nextLine();
    }

    private void showProducts(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            System.out.println(products.get(i).toString());
        }
    }
}

