package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.ErrorCode;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class LottoMachineTest {

    @ParameterizedTest
    @DisplayName("로또 생성기기가 입력된 값대로 테스트 되는지 확인")
    @MethodSource("provideInputMoney")
    void 입력된_금액만큼_로또가_생성되는지_확인(Integer money, Integer expectedSize) {
        LottoMachine lottoMachine = new LottoMachine();

        LottoTicket ticket = lottoMachine.issue(new Money(money));

        assertThat(ticket.getLottoRows()).hasSize(expectedSize);
    }

    private static Stream<Arguments> provideInputMoney() {
        return Stream.of(
            Arguments.of(10000, 10),
            Arguments.of(5000, 5),
            Arguments.of(1000, 1)
        );
    }

    @ParameterizedTest(name = "입력값 : \"{0}\"")
    @DisplayName("로또 생성기에 1000의 배수가 아닌 값이 입력으로 들어 왔을 때 예외 테스트")
    @ValueSource(ints = {1001, 999, 11111, 1234})
    void 입력된_금액이_1000원의_배수가_아니면_예외를_던지는지_확인(Integer inputMoney) {
        LottoMachine lottoMachine = new LottoMachine();

        assertThatThrownBy(() -> lottoMachine.issue(new Money(inputMoney)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorCode.NOT_MULTIPLE_OF_A_THOUSAND.getMessage());
    }

    @ParameterizedTest(name = "입력값 : \"{0}\"")
    @DisplayName("로또 생성기에 음수 또는 0이 입력 돈으로 들어왔을 때 예외 테스트")
    @ValueSource(ints = {0, -1, -125})
    void 입력된_금액이_0원_또는_음수인_경우_예외를_던지는지_확인(Integer inputMoney) {
        LottoMachine lottoMachine = new LottoMachine();

        assertThatThrownBy(() -> lottoMachine.issue(new Money(inputMoney)))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorCode.ZERO_OR_NEGATIVE_MONEY.getMessage());
    }

}