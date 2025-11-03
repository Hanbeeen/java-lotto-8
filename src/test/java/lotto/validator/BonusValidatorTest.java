package lotto.validator;

import lotto.support.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BonusValidatorTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 46, -1, 100})
    void bonus_범위_예외(int bonus) {
        assertThatThrownBy(() -> BonusValidator.validateBonusRange(bonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6})
    void bonus_중복_예외(int bonus) {
        assertThatThrownBy(() -> BonusValidator.validateBonusDuplicate(Arrays.asList(1, 2, 3, 4, 5, 6), bonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith(ErrorMessages.PREFIX);
    }

    @ParameterizedTest
    @ValueSource(ints = {7, 9, 45})
    void bonus_정상_통과(int bonus) {
        assertThatCode(() -> {
            BonusValidator.validateBonus(Arrays.asList(1, 2, 3, 4, 5, 6), bonus);
        }).doesNotThrowAnyException();
    }
}