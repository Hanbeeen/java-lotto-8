package lotto.domain;

import lotto.validator.BonusValidator;
import lotto.validator.LottoValidator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class WinningNumbers {
    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningNumbers(List<Integer> numbers, int bonusNumber) {
        LottoValidator.validateSize(numbers);
        LottoValidator.validateRange(numbers);
        LottoValidator.validateDuplicate(numbers);
        BonusValidator.validateBonus(numbers, bonusNumber);

        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        this.numbers = Collections.unmodifiableList(copy);
        this.bonusNumber = bonusNumber;
    }

    public MatchResult match(Lotto lotto) {
        int matchedCount = 0;
        boolean bonusMatched = false;
        for (int n : lotto.getNumbers()) {
            if (numbers.contains(n)) {
                matchedCount++;
            }
        }
        bonusMatched = lotto.getNumbers().contains(bonusNumber);
        return new MatchResult(matchedCount, bonusMatched);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}
