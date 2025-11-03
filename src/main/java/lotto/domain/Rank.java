package lotto.domain;

import static lotto.support.Constants.*;

public enum Rank {
    FIRST(6, false, PRIZE_FIRST),
    SECOND(5, true, PRIZE_SECOND),
    THIRD(5, false, PRIZE_THIRD),
    FOURTH(4, false, PRIZE_FOURTH),
    FIFTH(3, false, PRIZE_FIFTH),
    OOPS(0, false, PRIZE_NONE);

    private final int matchCount;
    private final boolean requireBonus;
    private final long prize;

    Rank(int matchCount, boolean requireBonus, long prize) {
        this.matchCount = matchCount;
        this.requireBonus = requireBonus;
        this.prize = prize;
    }

    public long getPrize() {
        return prize;
    }

    public static Rank findRankByMatchCountAndBonus(int matched, boolean bonusMatched) {
        if (matched == 6) return FIRST;
        if (matched == 5 && bonusMatched) return SECOND;
        if (matched == 5) return THIRD;
        if (matched == 4) return FOURTH;
        if (matched == 3) return FIFTH;
        return OOPS;
    }
}
