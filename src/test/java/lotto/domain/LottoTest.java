package lotto.domain;

import lotto.support.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

// Lotto 및 LottoValidator 단위 테스트
class LottoTest {
    @DisplayName("번호가_6개가_아니면_예외")
    @Test
    void 번호가_6개가_아니면_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);

        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @DisplayName("번호가_범위를_벗어나면_예외")
    @Test
    void 번호가_범위를_벗어나면_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);

        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @DisplayName("번호에_중복이_있으면_예외")
    @Test
    void 번호에_중복이_있으면_예외() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 1, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @DisplayName("오름차순_정렬되어_보관")
    @Test
    void 오름차순_정렬되어_보관() {
        Lotto lotto = new Lotto(List.of(6, 1, 3, 5, 2 ,4));
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }
}
