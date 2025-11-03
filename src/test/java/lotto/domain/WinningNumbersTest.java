package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.exception.ErrorCode;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class WinningNumbersTest {

    private static final Integer BALL_NUMBER = 7;
    private static final Integer WINNING_NUMBER_SIZE = 6;
    private static final Integer BALL_START_NUMBER = 1;
    private static final Integer BALL_END_NUMBER = 45;

    @ParameterizedTest(name = "당첨 번호 : \"{0}\"")
    @DisplayName("당첨 번호 생성 테스트")
    @MethodSource("provideWinningNumber")
    void createWinningNumberTest(List<Integer> winningNumbers) {
        WinningNumber winningNumber = new WinningNumber(winningNumbers);
        List<Integer> numbers = winningNumber.getNumbers();
        Integer bonusNumber = winningNumber.getBonusNumber();

        assertThat(numbers).hasSize(WINNING_NUMBER_SIZE);
        assertThat(bonusNumber).isBetween(BALL_START_NUMBER, BALL_END_NUMBER);
    }

    @ParameterizedTest(name = "당첨 번호: \"{0}\"")
    @DisplayName("당첨 번호 방어적 복사 테스트")
    @MethodSource("provideWinningNumber")
    void defensiveCopyTest(List<Integer> winningNumbers) {
        WinningNumber winningNumber = new WinningNumber(winningNumbers);

        List<Integer> numbers = winningNumber.getNumbers();
        numbers.removeFirst();
        Integer bonusNumber = winningNumber.getBonusNumber();
        bonusNumber += 1;

        assertThat(winningNumber.getNumbers()).hasSize(WINNING_NUMBER_SIZE);
        assertThat(numbers).hasSize(WINNING_NUMBER_SIZE - 1);
        assertThat(winningNumber.getBonusNumber()).isNotEqualTo(bonusNumber);
    }

    private static Stream<Arguments> provideWinningNumber() {
        return Stream.of(
            Arguments.of(Randoms.pickUniqueNumbersInRange(BALL_START_NUMBER, BALL_END_NUMBER, BALL_NUMBER)),
            Arguments.of(Randoms.pickUniqueNumbersInRange(BALL_START_NUMBER, BALL_END_NUMBER, BALL_NUMBER)),
            Arguments.of(Randoms.pickUniqueNumbersInRange(BALL_START_NUMBER, BALL_END_NUMBER, BALL_NUMBER)),
            Arguments.of(Randoms.pickUniqueNumbersInRange(BALL_START_NUMBER, BALL_END_NUMBER, BALL_NUMBER)),
            Arguments.of(Randoms.pickUniqueNumbersInRange(BALL_START_NUMBER, BALL_END_NUMBER, BALL_NUMBER)),
            Arguments.of(Randoms.pickUniqueNumbersInRange(BALL_START_NUMBER, BALL_END_NUMBER, BALL_NUMBER))
        );
    }

    @ParameterizedTest(name = "입력 : \"{0}\"")
    @DisplayName("당첨 번호 생성 시 입력 된 리스트의 값이 중복된 경우 예외 발생 테스트")
    @MethodSource("provideDuplicatedWinningNumber")
    void duplicatedNumberValidationTest(List<Integer> wrongNumbers) {
        assertThatThrownBy(() -> new WinningNumber(wrongNumbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorCode.DUPLICATED_BALL_NUMBER.getMessage());
    }

    private static Stream<Arguments> provideDuplicatedWinningNumber() {
        return Stream.of(
            Arguments.of(List.of(1, 2, 3, 3, 3, 3,3)),
            Arguments.of(List.of(1, 1, 1, 1, 1, 1, 1))
        );
    }

    @ParameterizedTest(name = "입력 : \"{0}\"")
    @DisplayName("당첨 번호 생성 시 입력된 리스트의 값이 음수 또는 0을 포함한 경우 예외 테스트")
    @MethodSource("provideZeroOrNegativeWinningNumber")
    void negativeOrZeroNumberValidationTest(List<Integer> zeroOrNegativeNumbers) {
        assertThatThrownBy(() -> new WinningNumber(zeroOrNegativeNumbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorCode.ZERO_OR_NEGATIVE_NUMBER.getMessage());
    }

    private static Stream<Arguments> provideZeroOrNegativeWinningNumber() {
        return Stream.of(
            Arguments.of(List.of(-1, 0, -6232, -3, -4, -5, -7)),
            Arguments.of(List.of(-1, -152, -112, -23, -4, -5, -123)),
            Arguments.of(List.of(-1, 0, -6232, -83, -54, -25, -15))
        );
    }

    @ParameterizedTest(name = "입력 : \"{0}\"")
    @DisplayName("당첨 번호 생성 시 입력된 리스트의 값이 7개가 아닌 경우 예외 테스트")
    @MethodSource("provideNotSevenSizeList")
    void winningNumberWithWrongSize(List<Integer> notSevenSizeNumbers){
        assertThatThrownBy(() -> new WinningNumber(notSevenSizeNumbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorCode.WRONG_WINNING_BALL_SIZE.getMessage());
    }

    private static Stream<Arguments> provideNotSevenSizeList(){
        return Stream.of(
            Arguments.of(List.of(1,2,3,4,5,6)),
            Arguments.of(List.of(1,2,3,4,5))
        );
    }
}
