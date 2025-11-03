package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoResultTest {

    @ParameterizedTest(name = "구매액 {1}원, 당첨 내역 {0} -> 예상 수익률 {2}")
    @DisplayName("당첨 내역에 따른 수익률을 계산하여 포맷팅하는지 테스트")
    @MethodSource("provideStatisticsAndRates")
    void calculateProfit(Map<Rank, Integer> statistics, int purchaseAmount, String expectedRates) {
        LottoResult lottoResult = new LottoResult(statistics, purchaseAmount);

        String profitRates = lottoResult.calculateProfit();

        assertThat(profitRates).isEqualTo(expectedRates);
    }

    private static Stream<Arguments> provideStatisticsAndRates() {
        return Stream.of(Arguments.of(Map.of(Rank.FIFTH, 1), 8000, "62.5"),
            Arguments.of(Map.of(), 1000, "0.0"),
            Arguments.of(Map.of(Rank.FOURTH, 1), 1000, "5,000.0"),
            Arguments.of(Map.of(Rank.FIRST, 1), 10000, "20,000,000.0"),
            Arguments.of(Map.of(Rank.FOURTH, 2, Rank.FIFTH, 1), 20000, "525.0"));
    }

}