import enums.ActionLetter;
import model.*;
import payment.CardAcceptor;
import payment.CoinAcceptor;
import payment.PaymentAcceptor;
import util.UniversalArray;
import util.UniversalArrayImpl;
import java.util.Scanner;

public class AppRunner {

    private final UniversalArray<Product> products = new UniversalArrayImpl<>();

    private PaymentAcceptor paymentAcceptor;

    private static boolean isExit = false;

    private AppRunner() {
        products.addAll(new Product[]{
                new Water(ActionLetter.B, 20),
                new CocaCola(ActionLetter.C, 50),
                new Soda(ActionLetter.D, 30),
                new Snickers(ActionLetter.E, 80),
                new Mars(ActionLetter.F, 80),
                new Pistachios(ActionLetter.G, 130)
        });
        paymentAcceptor = new CoinAcceptor(100);
    }

    public static void run() {
        AppRunner app = new AppRunner();
        while (!isExit) {
            app.startSimulation();
        }
    }

    private void startSimulation() {
        print("В автомате доступны:");
        showProducts(products);

        print(paymentAcceptor.getBalanceInfo());

        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        allowProducts.addAll(getAllowedProducts().toArray());
        if (allowProducts.size() == 0) {
            print("Ничего не купишь, кидай еще");
        }
        chooseAction(allowProducts);

    }

    private UniversalArray<Product> getAllowedProducts() {
        UniversalArray<Product> allowProducts = new UniversalArrayImpl<>();
        for (int i = 0; i < products.size(); i++) {
            if (paymentAcceptor.getAmount() >= products.get(i).getPrice()) {
                allowProducts.add(products.get(i));
            }
        }
        return allowProducts;
    }

    private void chooseAction(UniversalArray<Product> products) {
        print(" a - Пополнить баланс");
        showActions(products);
        print(" p - Сменить способ оплаты");
        print(" h - Выйти");
        String action = fromConsole().trim();
        if (action.length() != 1) {
            print("Недопустимая буква. Попробуйте еще раз.");
            return;
        }
        if ("a".equalsIgnoreCase(action)) {
            paymentAcceptor.replenish();
            return;
        }
        if ("p".equalsIgnoreCase(action)) {
            changePaymentAcceptor();
            return;
        }
        if ("h".equalsIgnoreCase(action)) {
            isExit = true;
            return;
        }
        try {
            ActionLetter letter = ActionLetter.valueOf(action.toUpperCase());
            for (int i = 0; i < products.size(); i++) {
                if (products.get(i).getActionLetter().equals(letter)) {
                    paymentAcceptor.setAmount(paymentAcceptor.getAmount() - products.get(i).getPrice());
                    print("Вы купили " + products.get(i).getName());
                    return;
                }
            }
            print("Недостаточно средств");
        } catch (IllegalArgumentException e) {
            print("Недопустимая буква. Попробуйте еще раз.");
            chooseAction(products);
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

    private void changePaymentAcceptor() {
        while (true) {
            print("1 - Монеты");
            print("2 - Банковская карта");
            print("0 - Отмена");
            String choice = fromConsole().trim();
            if ("1".equals(choice)) {
                paymentAcceptor = new CoinAcceptor(paymentAcceptor.getAmount());
                return;
            } else if ("2".equals(choice)) {
                paymentAcceptor = new CardAcceptor(paymentAcceptor.getAmount());
                return;
            } else if ("0".equals(choice)) {
                return;
            }
            print("Нет такого варианта, попробуйте еще раз");
        }
    }
}