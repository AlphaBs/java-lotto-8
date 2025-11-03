package lotto.domain;

import java.util.Collections;
import java.util.List;

public class LottoGameResult {
    private final List<LottoRank> ranks;

    public LottoGameResult(List<LottoRank> results) {
        this.ranks = results;
    }

    public List<LottoRank> getRanks() {
        return Collections.unmodifiableList(ranks);
    }

    public long count(LottoRank findRank) {
        return ranks.stream()
            .filter(rank -> rank == findRank)
            .count();
    }

    public Money sumPrize() {
        Money sum = Money.won(0);
        for (LottoRank rank : ranks) {
            Money prize = rank.getPrize();
            sum = sum.plus(prize);
        }
        return sum;
    }

    public double calculateRateOfReturn(Money price) {
        long total = ranks.size() * price.amount();
        long prize = sumPrize().amount();
        return (double) prize / total;
    }
}
