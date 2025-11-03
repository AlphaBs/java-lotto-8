package lotto;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoGame;
import lotto.domain.LottoStore;
import lotto.domain.Money;
import lotto.domain.generator.RandomLottoGenerator;
import org.junit.jupiter.api.Test;

public class LottoStoreTest {
    @Test
    void 로또_한장을_천원에_산다() {
        // Given
        LottoGame game = new LottoGame();
        LottoStore store = new LottoStore(game, new RandomLottoGenerator());

        // When
        List<Lotto> lottos = store.purchase(Money.won(1000));

        // Then
        assertThat(lottos.size()).isEqualTo(1);
    }

    @Test
    void 로또_열장을_만원에_산다() {
        // Given
        LottoGame game = new LottoGame();
        LottoStore store = new LottoStore(game, new RandomLottoGenerator());

        // When
        List<Lotto> lottos = store.purchase(Money.won(10000));

        // Then
        assertThat(lottos.size()).isEqualTo(10);
    }

    @Test
    void 로또를_0원치_구매하면_예외가_발생한다() {
        // Given
        LottoGame game = new LottoGame();
        LottoStore store = new LottoStore(game, new RandomLottoGenerator());

        // When Then
        assertThatThrownBy(() -> store.purchase(Money.won(0)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또를_음수로_구매하면_예외가_발생한다() {
        // Given
        LottoGame game = new LottoGame();
        LottoStore store = new LottoStore(game, new RandomLottoGenerator());

        // When Then
        assertThatThrownBy(() -> store.purchase(Money.won(-100)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또를_나누어떨어지지_않는_금액으로_구매하면_예외가_발생한다() {
        // Given
        LottoGame game = new LottoGame();
        LottoStore store = new LottoStore(game, new RandomLottoGenerator());

        // When Then
        assertThatThrownBy(() -> store.purchase(Money.won(1500)))
            .isInstanceOf(IllegalArgumentException.class);
    }
}
