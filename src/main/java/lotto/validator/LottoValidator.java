package lotto.validator;

import lotto.support.ErrorMessages;

import java.util.HashSet;
import java.util.List;

import static lotto.support.Constants.*;

public class LottoValidator {
    public static void validateSize(List<Integer> numbers) {
        if (numbers == null || numbers.size() != LOTTO_SIZE) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_LOTTO_SIZE.message());
        }
    }

    public static void validateRange(List<Integer> numbers) {
        for (Integer n : numbers) {
            if (n == null || n < MIN_NUMBER || n > MAX_NUMBER) {
                throw new IllegalArgumentException(ErrorMessages.INVALID_NUMBER_RANGE.message());
            }
        }
    }

    public static void validateDuplicate(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new IllegalArgumentException(ErrorMessages.DUPLICATE_NUMBER.message());
        }
    }
}
