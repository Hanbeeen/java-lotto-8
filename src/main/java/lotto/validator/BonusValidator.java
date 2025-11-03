package lotto.validator;

import lotto.support.ErrorMessages;

import java.util.List;

import static lotto.support.Constants.MAX_NUMBER;
import static lotto.support.Constants.MIN_NUMBER;

public class BonusValidator {
    public static void validateBonus(List<Integer> numbers, int bonus) {
        validateBonusRange(bonus);
        validateBonusDuplicate(numbers, bonus);
    }

    public static void validateBonusRange(int bonus) {
        if (bonus < MIN_NUMBER || bonus > MAX_NUMBER) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_NUMBER_RANGE.message());
        }
    }

    public static void validateBonusDuplicate(List<Integer> numbers, int bonus) {
        if (numbers.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessages.DUPLICATE_BONUS.message());
        }
    }
}
