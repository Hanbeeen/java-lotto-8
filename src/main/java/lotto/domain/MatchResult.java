package lotto.domain;

public final class MatchResult {
    private final int matchedCount;
    private final boolean bonusMatched;

    public MatchResult(int matchedCount, boolean bonusMatched) {
        this.matchedCount = matchedCount;
        this.bonusMatched = bonusMatched;
    }

    public int getMatchedCount() {
        return matchedCount;
    }

    public boolean isBonusMatched() {
        return bonusMatched;
    }

    public Rank getRank() {
        return Rank.findRankByMatchCountAndBonus(matchedCount, bonusMatched);
    }
}
