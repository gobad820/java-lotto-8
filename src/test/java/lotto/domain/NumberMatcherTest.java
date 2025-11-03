package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class NumberMatcherTest {

    @ParameterizedTest(name = "사용자 로또 : \"{0}\" 당첨 번호 : \"{1}\"")
    @MethodSource("provideLotto")
    @DisplayName("복권과 당첨 번호를 비교 시 순위 연산 테스트")
    void matchRankLottoAndBalls(
        Lotto userLotto, WinningNumber winningNumber, Rank rank
    ) {
        NumberMatcher numberMatcher = new NumberMatcher();
        Rank userRank = numberMatcher.match(userLotto, winningNumber);

        assertThat(userRank).isEqualTo(rank);
    }

    private static Stream<Arguments> provideLotto() {
        return Stream.of(
            Arguments.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new WinningNumber(List.of(1, 2, 3, 4, 5, 6, 7)),
                Rank.FIRST
            ),
            Arguments.of(
                new Lotto(List.of(1, 2, 3, 4, 7, 6)),
                new WinningNumber(List.of(1, 2, 3, 4, 5, 6, 7)),
                Rank.SECOND
            )
        );
    }

}
