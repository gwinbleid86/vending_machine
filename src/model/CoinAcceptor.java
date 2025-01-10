package model;

public class CoinAcceptor implements MoneyAcceptor {
    private int amount;

    public CoinAcceptor(int initialAmount) {
        this.amount = initialAmount;
    }

    @Override
    public void addAmount(int amount) {
        this.amount += amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void deductAmount(int amount) {
        this.amount -= amount;
    }

    @Override
    public boolean canAfford(int amount) {
        return this.amount >= amount;
    }
}