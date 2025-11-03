package lotto.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class MatchResultTest {
    @ParameterizedTest
    @MethodSource("mappingCases")
    void getRank_매핑(int matched, boolean bonus, Rank expected) {
        MatchResult matchResult = new MatchResult(matched, bonus);
        assertThat(matchResult.getRank()).isEqualTo(expected);
    }

    static Stream<Arguments> mappingCases() {
        return Stream.of(
                Arguments.of(6, false, Rank.FIRST),
                Arguments.of(6, true,  Rank.FIRST),
                Arguments.of(5, true,  Rank.SECOND),
                Arguments.of(5, false, Rank.THIRD),
                Arguments.of(4, false, Rank.FOURTH),
                Arguments.of(3, false, Rank.FIFTH),
                Arguments.of(3, true,  Rank.FIFTH)
        );
    }

    @ParameterizedTest
    @MethodSource("missCases")
    void getRank_미당첨(int matched, boolean bonus) {
        MatchResult matchResult = new MatchResult(matched, bonus);
        assertThat(matchResult.getRank().name()).isIn("OOPS");
    }

    static Stream<Arguments> missCases() {
        return Stream.of(
                Arguments.of(2, true),
                Arguments.of(2, false),
                Arguments.of(1, false),
                Arguments.of(0, false)
        );
    }
}
