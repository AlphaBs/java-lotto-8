package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개보다_적으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호가_1보다_작으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 1, 2, 3, 4, 5)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_번호가_45보다_크면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(43, 44, 45, 46, 47, 48)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 로또_숫자가_몇개_포함되었는지_셀_수_있다() {
        // Given
        Lotto lotto = new Lotto(List.of(2,4,6,8,10,12));

        // When
        int count = lotto.countMatchedNumbers(List.of(1,2,3,4,5,6,7,8,9,10));

        // Then
        assertThat(count).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(ints = {2,4,6,8,10,12})
    void 로또_숫자가_포함되어있다(int test) {
        // Given
        Lotto lotto = new Lotto(List.of(2,4,6,8,10,12));

        // When
        boolean actual = lotto.hasNumber(test);

        // Then
        assertThat(actual).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {1,3,5,7,9,13})
    void 로또_숫자가_포함되어있지_않다(int test) {
        // Given
        Lotto lotto = new Lotto(List.of(2,4,6,8,10,12));

        // When
        boolean actual = lotto.hasNumber(test);

        // Then
        assertThat(actual).isFalse();
    }

    @Test
    void 로또_번호를_문자열로_바꾼다() {
        // Given
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,6));

        // When
        String lottoString = lotto.toString();

        // Then
        assertThat(lottoString).isEqualTo("[1,2,3,4,5,6]");
    }
}
