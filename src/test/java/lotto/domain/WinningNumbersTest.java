package lotto.domain;

import lotto.support.ErrorMessages;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningNumbersTest {
    @Test
    void 당첨번호가_6개가_아니면_예외() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);

        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6, 7), 8))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @Test
    void 당첨번호가_범위를_벗어나면_예외() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(0, 2, 3, 4, 5, 6), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);

        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 46), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @Test
    void 당첨번호에_중복이_있으면_예외() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 1, 3, 4, 5, 6), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @Test
    void 보너스번호가_범위를_벗어나면_예외() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);

        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @Test
    void 보너스번호가_메인번호와_중복이면_예외() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @Test
    void 당첨번호는_오름차순_정렬되어_보관() {
        WinningNumbers winningNumbers = new WinningNumbers(List.of(8, 1, 6, 3, 2, 5), 7);
        assertThat(winningNumbers.getNumbers()).containsExactly(1, 2, 3, 5, 6, 8);
    }
}