package payment;

// Parent class for payment methods that pay from a balance (card, e-wallet).
// The common code (balance, checks, rounding) is written here once,
// so CardPayment and WalletPayment do not repeat it.
public abstract class BalancePayment implements PaymentMethod {
    private double balance;

    protected BalancePayment(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            System.out.println("Error: balance cannot be negative.");
        } else {
            this.balance = balance;
        }
    }

    protected double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    @Override
    public void pay(double amount) throws PaymentFailedException {
        if (amount <= 0) {
            throw new PaymentFailedException("Payment amount must be positive.");
        } else if (balance < amount) {
            throw new PaymentFailedException(getMethodName() + " declined: not enough money.");
        } else {
            balance = roundToTwoDecimals(balance - amount);
            System.out.println("Paid $" + String.format("%.2f", amount) + " with " + getMethodName()
                    + ". Balance left: $" + String.format("%.2f", balance));
        }
    }
}
