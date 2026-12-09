package payment;

public interface PaymentMethod {
    void pay(double amount) throws PaymentFailedException;
    String getMethodName();
}
