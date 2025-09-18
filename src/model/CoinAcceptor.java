package model;

public class CoinAcceptor implements PaymentSystem {
    private int balance;

    public CoinAcceptor(int initialAmount) {

        this.balance = initialAmount;
    }

    @Override
    public void addFunds(int amount) {
        balance += amount;
    }

   @Override
   public boolean pay(int amount) {
        if(balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
   }

   @Override
    public int getBalance() {
        return balance;
   }
}
