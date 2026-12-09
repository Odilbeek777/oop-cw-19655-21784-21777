package payment;

public class WalletPayment extends BalancePayment {
    private String walletName;
    private String phoneNumber;

    public WalletPayment(String walletName, String phoneNumber, double balance) {
        super(balance);
        this.walletName = walletName;
        this.phoneNumber = phoneNumber;
    }

    public String getWalletName() {
        return walletName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String getMethodName() {
        return walletName + " wallet (" + phoneNumber + ")";
    }
}
