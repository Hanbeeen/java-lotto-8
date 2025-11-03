package lotto.domain;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public final class WinningStatistics {

    private final EnumMap<Rank, Integer> counts;
    private final long totalPrize;
    private final BigDecimal roiPercent;

    public WinningStatistics(Map<Rank, Integer> counts, long totalPrize, BigDecimal roiPercent) {
        this.counts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            int count = counts.getOrDefault(rank, 0);
            this.counts.put(rank, count);
        }
        this.totalPrize = totalPrize;
        this.roiPercent = roiPercent;
    }

    public int getCount(Rank rank) {
        Integer count = counts.get(rank);
        if (count == null) return 0;
        return count;
    }

    public Map<Rank, Integer> getCounts() {
        return Collections.unmodifiableMap(counts);
    }

    public long getTotalPrize() {
        return totalPrize;
    }

    public BigDecimal getRoiPercent() {
        return roiPercent;
    }

    public String formatRoiPercent() {
        DecimalFormat df = new DecimalFormat("#,##0.0'%'");
        return df.format(roiPercent);
    }
}