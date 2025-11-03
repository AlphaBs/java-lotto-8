package lotto;

import lotto.domain.Lotto;
import lotto.domain.LottoGameResult;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import lotto.domain.Money;
import org.assertj.core.data.Offset;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoGameResultTest {
    @Test
    void 결과_리스트를_반환한다() {
        // Given
        List<LottoResult> results = createResults(
            LottoRank.FIRST,
            LottoRank.SECOND,
            LottoRank.THIRD
        );
        LottoGameResult gameResult = new LottoGameResult(results);

        // When
        List<LottoResult> actual = gameResult.getResults();

        // Then
        assertThat(actual).hasSize(3);
        assertThat(actual.get(0).rank()).isEqualTo(LottoRank.FIRST);
        assertThat(actual.get(1).rank()).isEqualTo(LottoRank.SECOND);
        assertThat(actual.get(2).rank()).isEqualTo(LottoRank.THIRD);
    }

    @Test
    void 결과_리스트는_수정할_수_없다() {
        // Given
        List<LottoResult> results = createResults(LottoRank.FIRST);
        LottoGameResult gameResult = new LottoGameResult(results);
        List<LottoResult> returnedResults = gameResult.getResults();

        // When & Then
        assertThatThrownBy(() -> returnedResults.add(createResult(LottoRank.SECOND)))
            .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void 등수별_개수를_카운트한다() {
        // Given
        List<LottoResult> results = createResults(
            LottoRank.FIRST,
            LottoRank.FIRST,
            LottoRank.SECOND,
            LottoRank.THIRD,
            LottoRank.THIRD,
            LottoRank.THIRD,
            LottoRank.MISS
        );
        LottoGameResult gameResult = new LottoGameResult(results);

        // When & Then
        assertThat(gameResult.countByRank(LottoRank.FIRST)).isEqualTo(2);
        assertThat(gameResult.countByRank(LottoRank.SECOND)).isEqualTo(1);
        assertThat(gameResult.countByRank(LottoRank.THIRD)).isEqualTo(3);
        assertThat(gameResult.countByRank(LottoRank.FOURTH)).isEqualTo(0);
        assertThat(gameResult.countByRank(LottoRank.FIFTH)).isEqualTo(0);
        assertThat(gameResult.countByRank(LottoRank.MISS)).isEqualTo(1);
    }

    @Test
    void 존재하지_않는_등수의_개수는_0이다() {
        // Given
        List<LottoResult> results = createResults(LottoRank.FIRST);
        LottoGameResult gameResult = new LottoGameResult(results);

        // When & Then
        assertThat(gameResult.countByRank(LottoRank.SECOND)).isEqualTo(0);
        assertThat(gameResult.countByRank(LottoRank.THIRD)).isEqualTo(0);
        assertThat(gameResult.countByRank(LottoRank.MISS)).isEqualTo(0);
    }

    @Test
    void 모든_등수의_상금을_합산한다() {
        // Given
        List<LottoResult> results = createResults(
            LottoRank.FIRST,      // 2,000,000,000
            LottoRank.SECOND,     // 30,000,000
            LottoRank.THIRD,      // 1,500,000
            LottoRank.FOURTH,     // 50,000
            LottoRank.FIFTH,      // 5,000
            LottoRank.MISS        // 0
        );
        LottoGameResult gameResult = new LottoGameResult(results);

        // When
        Money sum = gameResult.sumPrize();

        // Then
        long expected = 2_000_000_000L + 30_000_000L + 1_500_000L + 50_000L + 5_000L;
        assertThat(sum.getAmount()).isEqualTo(expected);
    }

    @Test
    void 중복된_등수의_상금을_합산한다() {
        // Given
        List<LottoResult> results = createResults(
            LottoRank.FIRST,   // 2,000,000,000
            LottoRank.FIRST,   // 2,000,000,000
            LottoRank.FIFTH,   // 5,000
            LottoRank.FIFTH    // 5,000
        );
        LottoGameResult gameResult = new LottoGameResult(results);

        // When
        Money sum = gameResult.sumPrize();

        // Then
        long expected = 2_000_000_000L * 2 + 5_000L * 2;
        assertThat(sum.getAmount()).isEqualTo(expected);
    }

    @Test
    void 수익률을_계산한다() {
        // Given
        List<LottoResult> results = createResults(
            LottoRank.FOURTH,  // 50,000
            LottoRank.FOURTH,  // 50,000
            LottoRank.MISS,    // 0
            LottoRank.MISS     // 0
        );
        LottoGameResult gameResult = new LottoGameResult(results);
        Money price = Money.won(1_000);

        // When
        double rateOfReturn = gameResult.calculateRateOfReturn(price);

        // Then
        // 총 구매 금액: 4 * 1,000 = 4,000
        // 총 당첨 금액: 50,000 * 2 = 100,000
        // 수익률: 100,000 / 4,000 = 25.0
        assertThat(rateOfReturn).isEqualTo(25.0);
    }

    @Test
    void 수익률이_1보다_작으면_손실이다() {
        // Given
        List<LottoResult> results = createResults(
            LottoRank.FIFTH, // 5,000
            LottoRank.MISS,
            LottoRank.MISS,
            LottoRank.MISS,
            LottoRank.MISS,
            LottoRank.MISS,
            LottoRank.MISS,
            LottoRank.MISS,
            LottoRank.MISS,
            LottoRank.MISS
        );
        LottoGameResult gameResult = new LottoGameResult(results);
        Money price = Money.won(1_000);

        // When
        double rateOfReturn = gameResult.calculateRateOfReturn(price);

        // Then
        // 총 구매 금액: 10 * 1,000 = 10,000
        // 총 당첨 금액: 5,000
        // 수익률: 5,000 / 10,000 = 0.5
        assertThat(rateOfReturn).isCloseTo(0.5, Offset.offset(0.01));
    }

    private List<LottoResult> createResults(LottoRank... ranks) {
        List<LottoResult> results = new ArrayList<>();
        for (LottoRank rank : ranks) {
            results.add(createResult(rank));
        }
        return results;
    }

    private LottoResult createResult(LottoRank rank) {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        return new LottoResult(rank, lotto);
    }
}

