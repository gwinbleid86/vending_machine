package model;

public interface PaymentSystem {
    void addFunds(int amount);
    boolean pay(int amount);
    int getBalance();
}
