package payment;

public interface PaymentAcceptor {

    int getAmount();

    void setAmount(int amount);

    void replenish();

    String getBalanceInfo();
}