package lotto;

public class Money {
    public static final String CURRENCY_WON = "₩";

    public static Money won(long amount) {
        return new Money(amount, CURRENCY_WON);
    }

    private final long amount;
    private final String currency;

    private Money(long amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public long getAmount() {
        return amount;
    }

    public String getCurrency() {
        return this.currency;
    }
}
