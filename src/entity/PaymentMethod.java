package entity;

public enum PaymentMethod {
    UPI("UPI"),
    CARD("Card"),
    NET_BANKING("NetBanking"),
    WALLET("Wallet"),
    CASH("Cash");

    private final String value;

    PaymentMethod(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static PaymentMethod fromString(String text) {
        for (PaymentMethod method : PaymentMethod.values()) {
            if (method.value.equalsIgnoreCase(text)) {
                return method;
            }
        }
        throw new IllegalArgumentException("No constant with text " + text + " found");
    }
}