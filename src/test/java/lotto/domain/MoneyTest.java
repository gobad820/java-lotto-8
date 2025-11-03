package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.exception.ErrorCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MoneyTest {

    @ParameterizedTest(name = "입력금액 \"{0}\"")
    @DisplayName("정상적인 금액이 입력되었을 때 Money 객체의 정상 생성 테스트")
    @ValueSource(ints = {1000, 2000, 50000, 800000})
    void getAmountTest(int input) {
        Money money = new Money(input);

        int amount = money.getAmount();

        assertThat(amount).isEqualTo(input);
    }

    @ParameterizedTest(name = "입력금액 \"{0}\"")
    @DisplayName("음수 또는 0인 금액이 입력되었을 때 예외 처리 테스트")
    @ValueSource(ints = {-1, 0, -1000, -800000})
    void getAmountTestWithZeroOrNegative(int input) {
        assertThatThrownBy(() -> new Money(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorCode.ZERO_OR_NEGATIVE_MONEY.getMessage());
    }

    @ParameterizedTest(name = "입력금액 \"{0}\"")
    @DisplayName("1000의 배수가 아닌 금액이 입력되었을 때 예외 처리 테스트")
    @ValueSource(ints = {1001, 2340, 51200, 11234556})
    void getAmountTestWithNotMultipleOfThousand(int input) {
        assertThatThrownBy(() -> new Money(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorCode.NOT_MULTIPLE_OF_A_THOUSAND.getMessage());
    }

}