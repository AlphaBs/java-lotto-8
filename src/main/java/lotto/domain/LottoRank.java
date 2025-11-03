package lotto.domain;

public enum LottoRank {
    FIRST(Money.won(2_000_000_000L), "6개 일치 (2,000,000,000원)"),
    SECOND(Money.won(30_000_000L), "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(Money.won(1_500_000L), "5개 일치 (1,500,000원)"),
    FOURTH(Money.won(50_000L), "4개 일치 (50,000원)"),
    FIFTH(Money.won(5_000L), "3개 일치 (5,000원)"),
    MISS(Money.won(0L), "꽝");

    private final Money prize;
    private final String description;

    LottoRank(Money prize, String description) {
        this.prize = prize;
        this.description = description;
    }

    public Money getPrize() {
        return prize;
    }

    @Override
    public String toString() {
        return description;
    }
}
