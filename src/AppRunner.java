import enums.ActionLetter;
import model.*;
import util.UniversalArray;
import util.UniversalArrayImpl;

import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();
    private final PaymentSystem paymentSystem;


    private static boolean isExit = false;

    private AppRunner(PaymentSystem paymentSystem) {
        products.addAll(new Product[]{
                new Water(ActionLetter.B, 20),
                new CocaCola(ActionLetter.C, 50),
                new Soda(ActionLetter.D, 30),
                new Snickers(ActionLetter.E, 80),
                new Mars(ActionLetter.F, 80),
                new Pistachios(ActionLetter.G, 130)
        });
        this.paymentSystem = paymentSystem;

    }

    public static void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите способ оплаты:");
        System.out.println("1 - Монеты");
        System.out.println("2 - Банковская карта");

        String choice = scanner.nextLine();
        PaymentSystem ps;

        if ("2".equals(choice)) {
            ps = new CardAcceptor(500);
            System.out.println("Выбран режим оплаты картой.");
        } else {
            ps = new CoinAcceptor(100);
            System.out.println("Выбран режим оплаты монетами.");
        }

        AppRunner app = new AppRunner(ps);
        while (!isExit) {
            app.startSimulation();
        }
    }

    private void startSimulation() {
        print("В автомате доступны:");
        showProducts(products);

        print("Баланс: " + paymentSystem.getBalance());

        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        allowProducts.addAll(getAllowedProducts().toArray());
        chooseAction(allowProducts);

    }

    private UniversalArray<Product> getAllowedProducts() {
        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        for (int i = 0; i < products.size(); i++) {
            if (paymentSystem.getBalance() >= products.get(i).getPrice()) {
                allowProducts.add(products.get(i));
            }
        }
        return allowProducts;
    }

    private void chooseAction(UniversalArray<Product> products) {
        print(" a - Пополнить баланс");
        showActions(products);
        print(" a - Пополнить баланс");
        print(" h - Выйти");
        String action = fromConsole().trim();
        if (action.isEmpty()) {
            print("Введите букву/цифру действия.");
            return;
        }
        action = action.substring(0, 1);


        if ("a".equalsIgnoreCase(action)) {
            print("Введите сумму пополнения:");
            try {
                int add = Integer.parseInt(fromConsole().trim());
                if (add > 0) {
                    paymentSystem.addFunds(add);
                    print("Баланс пополнен. Текущий баланс: " + paymentSystem.getBalance());
                } else {
                    print("Сумма должна быть положительной.");
                }
            } catch (NumberFormatException e) {
                print("Нужно ввести число.");
            }
            return;
        }


        if ("h".equalsIgnoreCase(action)) {
            isExit = true;
            return;
        }


        }

        try {
            ActionLetter chosen = ActionLetter.valueOf(action.toUpperCase());
            boolean handled = false;
            for (int i = 0; i < products.size(); i++) {

                Product p = products.get(i);
                if (p.getActionLetter().equals(chosen)) {
                    if (paymentSystem.pay(p.getPrice())) {
                        print("Вы купили " + p.getName());
                    } else {
                        print("Недостаточно средств.");
                    }
                    handled = true;
                    break;
                }
            }
          
            if (!handled) {
                print("Такого товара нет. Попробуйте снова.");
            }
        } catch (IllegalArgumentException e) {

            print("Недопустимая буква. Попробуйте ещё раз.");

            if ("h".equalsIgnoreCase(action)) {
                isExit = true;
            } else {
                chooseAction(products);
            }

        }
    }

    private void showActions(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(String.format(" %s - %s", products.get(i).getActionLetter().getValue(), products.get(i).getName()));
        }
    }

    private String fromConsole() {
        return new Scanner(System.in).nextLine();
    }

    private void showProducts(UniversalArray<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            print(products.get(i).toString());
        }
    }

    private void print(String msg) {
        System.out.println(msg);
    }
}