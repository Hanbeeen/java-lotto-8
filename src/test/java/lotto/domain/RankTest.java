package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {
    @DisplayName("매칭 수와보너스 여부에 따라 올바른 Rank로 매핑된다")
    @ParameterizedTest
    @MethodSource("mappingCases")
    void 랭크_매핑(int matched, boolean bonus, Rank expected) {
        assertThat(Rank.findRankByMatchCountAndBonus(matched, bonus)).isEqualTo(expected);
    }

    static Stream<Arguments> mappingCases() {
        return Stream.of(
                Arguments.of(6, false, Rank.FIRST),
                Arguments.of(6, true,  Rank.FIRST),
                Arguments.of(5, true,  Rank.SECOND),
                Arguments.of(5, false, Rank.THIRD),
                Arguments.of(4, false, Rank.FOURTH),
                Arguments.of(3, false, Rank.FIFTH),
                Arguments.of(2, true,  Rank.OOPS),
                Arguments.of(0, false, Rank.OOPS)
        );
    }

    @DisplayName("각 Rank의 상금이 요구사항과 일치한다")
    @ParameterizedTest
    @MethodSource("prizeCases")
    void 각_Rank의_상금이_요구사항과_일치한다(Rank rank, long expectedPrize) {
        assertThat(rank.getPrize()).isEqualTo(expectedPrize);
    }

    static Stream<Arguments> prizeCases() {
        return Stream.of(
                Arguments.of(Rank.FIRST, 2_000_000_000L),
                Arguments.of(Rank.SECOND,   30_000_000L),
                Arguments.of(Rank.THIRD,     1_500_000L),
                Arguments.of(Rank.FOURTH,       50_000L),
                Arguments.of(Rank.FIFTH,         5_000L),
                Arguments.of(Rank.OOPS,              0L)
        );
    }
}