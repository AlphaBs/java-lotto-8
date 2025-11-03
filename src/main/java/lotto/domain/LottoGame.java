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
        List<LottoResult> results = lottos.stream()
            .map(lotto -> new LottoResult(
                getRank(lotto, numbers, bonus),
                lotto))
            .toList();

        isEnd = true;
        return new LottoGameResult(results);
    }

    private LottoRank getRank(Lotto lotto, List<Integer> numbers, int bonus) {
        int matchedNumbers = lotto.countMatchedNumbers(numbers);
        boolean bonusMatched = lotto.hasNumber(bonus);

        if (matchedNumbers == 6) {
            return LottoRank.FIRST;
        }

        if (matchedNumbers == 5 && bonusMatched) {
            return LottoRank.SECOND;
        }

        if (matchedNumbers == 5) {
            return LottoRank.THIRD;
        }

        if (matchedNumbers == 4) {
            return LottoRank.FOURTH;
        }

        if (matchedNumbers == 3) {
            return LottoRank.FIFTH;
        }

        return LottoRank.MISS;
    }
}
