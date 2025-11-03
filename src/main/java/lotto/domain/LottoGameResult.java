package lotto.domain;

import java.util.Collections;
import java.util.List;

public class LottoGameResult {
    private final List<LottoResult> results;

    public LottoGameResult(List<LottoResult> results) {
        this.results = results;
    }

    public List<LottoResult> getResults() {
        return Collections.unmodifiableList(results);
    }

    public long countByRank(LottoRank rank) {
        return results.stream()
            .map(LottoResult::rank)
            .filter(rank::equals)
            .count();
    }

    public Money sumPrize() {
        Money sum = Money.won(0);
        for (LottoResult result : results) {
            Money prize = result.rank().getPrize();
            sum = sum.plus(prize);
        }
        return sum;
    }

    public double calculateRateOfReturn(Money price) {
        long total = results.size() * price.getAmount();
        long prize = sumPrize().getAmount();
        return (double) prize / total;
    }
}
