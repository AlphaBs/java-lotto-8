package lotto.domain;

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

    public Money plus(Money money) {
        if (!this.currency.equals(money.getCurrency())) {
            throw new IllegalArgumentException("[ERROR] 단위가 다른 돈을 더할 수 없습니다.");
        }

        long newAmount = this.amount + money.getAmount();
        return new Money(newAmount, this.currency);
    }
}
