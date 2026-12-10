package payment;

import java.util.Scanner;

public class CoinAcceptor implements PaymentAcceptor {
    private int amount;

    public CoinAcceptor(int amount) {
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
        System.out.println("Бросьте монету (1, 2, 5, 10):");
        int coin;
        try {
            coin = Integer.parseInt(new Scanner(System.in).nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Нужно ввести число");
            return;
        }
        if (coin == 1 || coin == 2 || coin == 5 || coin == 10) {
            amount += coin;
        } else {
            System.out.println("Такие монеты не принимаются");
        }
    }

    @Override
    public String getBalanceInfo() {
        return "Монет на сумму: " + amount;
    }
}