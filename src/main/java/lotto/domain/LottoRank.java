package lotto.domain;

public enum LottoRank {
    FIRST(Money.won(2_000_000_000L), 6, false),
    SECOND(Money.won(30_000_000L), 5, true),
    THIRD(Money.won(1_500_000L), 5, false),
    FOURTH(Money.won(50_000L), 4, false),
    FIFTH(Money.won(5_000L), 3, false),
    MISS(Money.won(0L), 0, false);

    private final Money prize;
    private final int matchedNumbers;
    private final boolean isBonusMatched;

    LottoRank(Money prize, int matchedNumbers, boolean isBonusMatched) {
        this.prize = prize;
        this.matchedNumbers = matchedNumbers;
        this.isBonusMatched = isBonusMatched;
    }

    public Money getPrize() {
        return prize;
    }

    @Override
    public String toString() {
        String matchText = matchedNumbers + "개 일치";
        if (isBonusMatched) {
            matchText += ", 보너스 볼 일치";
        }
        return matchText + " (" + prize + ")";
    }

    public boolean isMatch(int matchedNumbers, boolean bonusMatched) {
        return (this.matchedNumbers == matchedNumbers) && (this.isBonusMatched == bonusMatched);
    }
}
