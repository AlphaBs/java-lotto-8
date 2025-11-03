package lotto;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoGame;
import lotto.domain.LottoGameResult;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import lotto.domain.LottoStore;
import lotto.domain.Money;
import lotto.domain.generator.LottoGenerator;
import lotto.domain.generator.RandomLottoGenerate;

public class Application {
    public static void main(String[] args) {
        LottoGame game = new LottoGame();
        LottoGenerator generator = new RandomLottoGenerate();
        LottoStore store = new LottoStore(game, generator);
        List<Lotto> lottos = store.purchase(Money.won(100000));
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
        LottoGameResult results = game.draw(List.of(1,2,3,4,5,6), 7);
        for (LottoResult result : results.getResults()) {
            System.out.println(result);
        }
        for (LottoRank rank : LottoRank.values()) {
            System.out.println(rank + " : " + results.countByRank(rank));
        }
        System.out.println(results.calculateRateOfReturn(LottoStore.LOTTO_PRICE));
    }
}
