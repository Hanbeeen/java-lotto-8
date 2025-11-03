package lotto.service;

import lotto.domain.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ResultCalculatorTest {

    private static Lotto lotto(int a, int b, int c, int d, int e, int f) {
        return new Lotto(List.of(a, b, c, d, e, f));
    }

    @DisplayName("등수별 개수/총상금/수익률 계산")
    @Test
    void 종합_집계() {
        WinningNumbers winning = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        List<Lotto> tickets = List.of(
                lotto(1,2,3,4,5,6),
                lotto(1,2,3,4,5,7),
                lotto(1,2,3,4,5,8),
                lotto(1,2,3,4,9,10),
                lotto(1,2,3,11,12,13),
                lotto(10,20,21,22,23,24)
        );
        long purchase = tickets.size() * 1000L;

        WinningStatistics stats = ResultCalculator.calculate(tickets, winning, purchase);

        assertThat(stats.getCount(Rank.FIRST)).isEqualTo(1);
        assertThat(stats.getCount(Rank.SECOND)).isEqualTo(1);
        assertThat(stats.getCount(Rank.THIRD)).isEqualTo(1);
        assertThat(stats.getCount(Rank.FOURTH)).isEqualTo(1);
        assertThat(stats.getCount(Rank.FIFTH)).isEqualTo(1);

        assertThat(stats.getTotalPrize()).isEqualTo(2_031_555_000L);

        BigDecimal percent = stats.getRoiPercent();
        assertThat(percent.scale()).isEqualTo(1);

        String formatted = stats.formatRoiPercent();
        assertThat(formatted).matches("[0-9,]+\\.[0-9]%");
    }

    @DisplayName("수익률 반올림")
    @Test
    void 수익률_반올림_예시() {
        WinningNumbers winning = new WinningNumbers(List.of(1,2,3,4,5,6), 7);
        List<Lotto> tickets = List.of(
                lotto(1,3,5,7,40,41),
                lotto(10,11,12,13,14,15),
                lotto(16,17,18,19,20,21),
                lotto(22,23,24,25,26,27),
                lotto(28,29,30,31,32,33),
                lotto(34,35,36,37,38,39),
                lotto(40,41,42,43,44,45),
                lotto(8,10,12, 14, 16 ,18)
        );
        long purchase = 8_000L;

        WinningStatistics stats = ResultCalculator.calculate(tickets, winning, purchase);

        assertThat(stats.getCount(Rank.FIFTH)).isEqualTo(1);
        assertThat(stats.getTotalPrize()).isEqualTo(5_000L);
        assertThat(stats.getRoiPercent()).isEqualByComparingTo(new BigDecimal("62.5"));
        assertThat(stats.formatRoiPercent()).isEqualTo("62.5%");
    }
}