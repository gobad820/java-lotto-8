package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class RankTest {


    @ParameterizedTest(name = "일치하는 공의 개수 : \"{0}\", 보너스 공: \"{1}\" -> 등수 : \"{2}\"")
    @DisplayName("입력된 공의 개수에 알맞은 등수가 맞게 나오는지 테스트")
    @MethodSource("provideMatchCountAndRank")
    void ofTest(int matchCount, boolean bonusBall, Rank expectedRank) {
        Rank rank = Rank.of(matchCount, bonusBall);

        assertThat(rank).isEqualTo(expectedRank);
    }

    private static Stream<Arguments> provideMatchCountAndRank() {
        return Stream.of(
            Arguments.of(6, false, Rank.FIRST),
            Arguments.of(5, true, Rank.SECOND),
            Arguments.of(5, false, Rank.THIRD),
            Arguments.of(4, false, Rank.FOURTH),
            Arguments.of(3, false, Rank.FIFTH),
            Arguments.of(2, false, Rank.NONE),
            Arguments.of(2, true, Rank.NONE)
        );
    }

}