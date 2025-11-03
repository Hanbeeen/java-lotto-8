package lotto.service;

import lotto.domain.*;
import lotto.support.ErrorMessages;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public final class ResultCalculator {

    private ResultCalculator() { }

    public static WinningStatistics calculate(List<Lotto> tickets, WinningNumbers winningNumbers, long purchaseAmount) {
        Map<Rank, Integer> counts = initCounts();
        for (Lotto ticket : tickets) {
            MatchResult result = winningNumbers.match(ticket);
            Rank rank = result.getRank();
            counts.put(rank, counts.get(rank) + 1);
        }

        long totalPrize = sumPrize(counts);
        BigDecimal yieldPercent = computeRoiPercent(totalPrize, purchaseAmount);
        return new WinningStatistics(counts, totalPrize, yieldPercent);
    }

    private static Map<Rank, Integer> initCounts() {
        EnumMap<Rank, Integer> counts = new EnumMap<>(Rank.class);
        counts.put(Rank.FIRST, 0);
        counts.put(Rank.SECOND, 0);
        counts.put(Rank.THIRD, 0);
        counts.put(Rank.FOURTH, 0);
        counts.put(Rank.FIFTH, 0);
        counts.put(Rank.OOPS, 0);
        return counts;
    }

    private static long sumPrize(Map<Rank, Integer> counts) {
        long sum = 0L;
        sum += (long) counts.get(Rank.FIRST) * Rank.FIRST.getPrize();
        sum += (long) counts.get(Rank.SECOND) * Rank.SECOND.getPrize();
        sum += (long) counts.get(Rank.THIRD) * Rank.THIRD.getPrize();
        sum += (long) counts.get(Rank.FOURTH) * Rank.FOURTH.getPrize();
        sum += (long) counts.get(Rank.FIFTH) * Rank.FIFTH.getPrize();
        return sum;
    }

    private static BigDecimal computeRoiPercent(long totalPrize, long purchaseAmount) {
        if (purchaseAmount <= 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_MONEY_RANGE.message());
        }
        BigDecimal prize = BigDecimal.valueOf(totalPrize);
        BigDecimal paid  = BigDecimal.valueOf(purchaseAmount);
        BigDecimal roi = prize.divide(paid, 6, RoundingMode.HALF_UP);
        BigDecimal roiPercent = roi.multiply(BigDecimal.valueOf(100));
        return roiPercent.setScale(1, RoundingMode.HALF_UP);
    }
}