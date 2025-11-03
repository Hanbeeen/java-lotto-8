package lotto.random;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

import static lotto.support.Constants.*;

public final class LottoNumberGenerator {
    public List<Integer> generateUniqueLottoNumbers() {
        return Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE);
    }
}
