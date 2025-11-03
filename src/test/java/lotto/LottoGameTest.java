package lotto;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoGame;
import lotto.domain.LottoGameResult;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoGameTest {
    @Test
    void 당첨_1등_6개일치() {
        // Given
        LottoGame game = new LottoGame();

        // When
        game.add(new Lotto(List.of(1,2,3,4,5,6)));
        LottoGameResult gameResult = game.draw(List.of(1,2,3,4,5,6), 7);
        List<LottoResult> results = gameResult.getResults();

        // Then
        assertThat(results.size()).isEqualTo(1);
        assertThat(results.getFirst().rank()).isEqualTo(LottoRank.FIRST);
    }

    @Test
    void 당첨_2등_5개일치_보너스() {
        // Given
        LottoGame game = new LottoGame();

        // When
        game.add(new Lotto(List.of(1,2,7,4,5,6)));
        LottoGameResult gameResult = game.draw(List.of(1,2,3,4,5,6), 7);
        List<LottoResult> results = gameResult.getResults();

        // Then
        assertThat(results.size()).isEqualTo(1);
        assertThat(results.getFirst().rank()).isEqualTo(LottoRank.SECOND);
    }

    @Test
    void 당첨_3등_5개일치() {
        // Given
        LottoGame game = new LottoGame();

        // When
        game.add(new Lotto(List.of(1,2,9,4,5,6)));
        LottoGameResult gameResult = game.draw(List.of(1,2,3,4,5,6), 7);
        List<LottoResult> results = gameResult.getResults();

        // Then
        assertThat(results.size()).isEqualTo(1);
        assertThat(results.getFirst().rank()).isEqualTo(LottoRank.THIRD);
    }

    @Test
    void 당첨_4등_4개일치() {
        // Given
        LottoGame game = new LottoGame();

        // When
        game.add(new Lotto(List.of(1,2,3,4,21,45)));
        LottoGameResult gameResult = game.draw(List.of(1,2,3,4,5,6), 7);
        List<LottoResult> results = gameResult.getResults();

        // Then
        assertThat(results.size()).isEqualTo(1);
        assertThat(results.getFirst().rank()).isEqualTo(LottoRank.FOURTH);
    }

    @Test
    void 당첨_5등_3개일치() {
        // Given
        LottoGame game = new LottoGame();

        // When
        game.add(new Lotto(List.of(1,2,3,21,34,45)));
        LottoGameResult gameResult = game.draw(List.of(1,2,3,4,5,6), 7);
        List<LottoResult> results = gameResult.getResults();

        // Then
        assertThat(results.size()).isEqualTo(1);
        assertThat(results.getFirst().rank()).isEqualTo(LottoRank.FIFTH);
    }

    @Test
    void 꽝_2개일치() {
        // Given
        LottoGame game = new LottoGame();

        // When
        game.add(new Lotto(List.of(1,2,13,14,15,16)));
        LottoGameResult gameResult = game.draw(List.of(1,2,3,4,5,6), 7);
        List<LottoResult> results = gameResult.getResults();

        // Then
        assertThat(results.size()).isEqualTo(1);
        assertThat(results.getFirst().rank()).isEqualTo(LottoRank.MISS);
    }

    @Test
    void 모든_결과_포함() {
        // Given
        LottoGame game = new LottoGame();

        // When
        game.add(new Lotto(List.of(1,2,3,4,5,6)));
        game.add(new Lotto(List.of(1,2,3,4,5,7)));
        game.add(new Lotto(List.of(1,2,3,4,5,8)));
        game.add(new Lotto(List.of(1,2,3,4,10,11)));
        game.add(new Lotto(List.of(1,2,3,10,11,12)));
        game.add(new Lotto(List.of(1,2,10,11,12,13)));
        LottoGameResult gameResult = game.draw(List.of(1,2,3,4,5,6), 7);
        List<LottoResult> results = gameResult.getResults();

        // Then
        List<LottoRank> ranks = results.stream()
            .map(LottoResult::rank)
            .toList();
        assertThat(ranks.size()).isEqualTo(6);
        assertThat(ranks).contains(LottoRank.FIRST);
        assertThat(ranks).contains(LottoRank.SECOND);
        assertThat(ranks).contains(LottoRank.THIRD);
        assertThat(ranks).contains(LottoRank.FOURTH);
        assertThat(ranks).contains(LottoRank.FIFTH);
        assertThat(ranks).contains(LottoRank.MISS);
    }

    @Test
    void 게임이_종료된_후_로또를_추가하면_예외가_발생한다() {
        LottoGame game = new LottoGame();

        game.draw(List.of(1,2,3,4,5,6), 7);
        assertThatThrownBy(() -> game.add(new Lotto(List.of(1,2,3,4,5,6))))
            .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void 게임이_종료된_후_추첨을_시도하면_예외가_발생한다() {
        LottoGame game = new LottoGame();

        game.draw(List.of(1,2,3,4,5,6), 7);
        assertThatThrownBy(() -> game.draw(List.of(1,2,3,4,5,6), 7))
            .isInstanceOf(IllegalStateException.class);
    }
}
