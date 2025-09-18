package model;

public class CardAcceptor implements PaymentSystem {
 private int balance;

 public CardAcceptor(int initialBalance) {
     this.balance = initialBalance;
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
