package lotto.domain;

public record Money(long amount, String currency) {
    public static final String CURRENCY_WON = "원";

    public static Money won(long amount) {
        return new Money(amount, CURRENCY_WON);
    }

    public Money plus(Money money) {
        if (!this.currency.equals(money.currency())) {
            throw new IllegalArgumentException("[ERROR] 단위가 다른 돈을 더할 수 없습니다.");
        }

        long newAmount = this.amount + money.amount();
        return new Money(newAmount, this.currency);
    }

    @Override
    public String toString() {
        return String.format("%,d", this.amount()) + this.currency();
    }
}
