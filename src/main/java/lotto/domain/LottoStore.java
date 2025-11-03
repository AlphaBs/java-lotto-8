package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.generator.LottoGenerator;

public class LottoStore {
    public static final Money LOTTO_PRICE = Money.won(1000);

    private final LottoGame game;
    private final LottoGenerator lottoGenerator;

    public LottoStore(LottoGame game, LottoGenerator lottoGenerator) {
        this.game = game;
        this.lottoGenerator = lottoGenerator;
    }

    public List<Lotto> purchase(Money money) {
        validateMoneyForLotto(money);

        long amount = money.getAmount() / LOTTO_PRICE.getAmount();
        return purchase(amount);
    }

    private void validateMoneyForLotto(Money money) {
        if (!money.getCurrency().equals(Money.CURRENCY_WON)) {
            throw new IllegalArgumentException("[ERROR] 원화로만 구매할 수 있습니다.");
        }

        if (money.getAmount() <= 0) {
            throw new IllegalArgumentException("[ERROR] 구매할 금액은 0보다 커야 합니다.");
        }

        if (money.getAmount() % LOTTO_PRICE.getAmount() != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 가격으로 나누어 떨어지지 않는 금액입니다.");
        }
    }

    private List<Lotto> purchase(long amount) {
        List<Lotto> newLottos = new ArrayList<>();
        for (long i = 0; i < amount; i++) {
            Lotto newLotto = lottoGenerator.generate();
            newLottos.add(newLotto);
            game.add(newLotto);
        }
        return newLottos;
    }
}
