package model;

public interface MoneyAcceptor {
    void addAmount(int amount);
    int getAmount();
    void deductAmount(int amount);
    boolean canAfford(int amount);
}
