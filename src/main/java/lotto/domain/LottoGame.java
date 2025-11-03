package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class LottoGame {
    private final List<Lotto> lottos = new ArrayList<>();
    private boolean isEnd = false;

    public void add(Lotto lotto) {
        if (isEnd) {
            throw new IllegalStateException("[ERROR] 이미 종료된 게임입니다.");
        }

        lottos.add(lotto);
    }

    public LottoGameResult draw(List<Integer> numbers, int bonus) {
        if (isEnd) {
            throw new IllegalStateException("[ERROR] 이미 종료된 게임입니다.");
        }

        Lotto.validateNumbers(numbers);
        List<LottoRank> results = lottos.stream()
            .map(lotto -> findRank(lotto, numbers, bonus))
            .toList();

        isEnd = true;
        return new LottoGameResult(results);
    }

    private LottoRank findRank(Lotto lotto, List<Integer> numbers, int bonus) {
        int matchedNumbers = lotto.countMatchedNumbers(numbers);
        boolean bonusMatched = lotto.hasNumber(bonus);

        for (LottoRank rank : LottoRank.values()) {
            if (rank.isMatch(matchedNumbers, bonusMatched)) {
                return rank;
            }
        }

        return LottoRank.MISS;
    }
}
