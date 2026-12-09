package payment;

public class CardPayment extends BalancePayment {
    private String cardNumber;
    private String holderName;

    public CardPayment(String cardNumber, String holderName, double balance) {
        super(balance);
        this.cardNumber = cardNumber;
        this.holderName = holderName;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getMaskedNumber() {
        if (cardNumber.length() < 4) {
            return "****";
        } else {
            return "**** " + cardNumber.substring(cardNumber.length() - 4);
        }
    }

    @Override
    public String getMethodName() {
        return "Card " + getMaskedNumber();
    }
}
