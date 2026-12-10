package payment;

import java.util.Scanner;

public class CardAcceptor implements PaymentAcceptor {
    private int amount;

    public CardAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public void replenish() {
        Scanner scanner = new Scanner(System.in);

        String cardNumber = readDigits(scanner, "Введите номер карты (0 - отмена):", 16,
                "Номер карты должен состоять из 16 цифр");
        if (cardNumber == null) {
            return;
        }

        String password = readDigits(scanner, "Введите одноразовый пароль (0 - отмена):", 4,
                "Неверный пароль");
        if (password == null) {
            return;
        }

        while (true) {
            System.out.println("Введите сумму пополнения (0 - отмена):");
            String line = scanner.nextLine().trim();
            if (line.equals("0")) {
                return;
            }
            int sum;
            try {
                sum = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести число");
                continue;
            }
            if (sum > 0) {
                amount += sum;
                return;
            }
            System.out.println("Сумма должна быть больше нуля");
        }
    }

    private String readDigits(Scanner scanner, String message, int length, String error) {
        while (true) {
            System.out.println(message);
            String str = scanner.nextLine().trim();
            if (str.equals("0")) {
                return null;
            }
            if (isDigits(str, length)) {
                return str;
            }
            System.out.println(error);
        }
    }

    private boolean isDigits(String str, int length) {
        if (str.length() != length) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    @Override
    public String getBalanceInfo() {
        return "Баланс карты: " + amount;
    }
}