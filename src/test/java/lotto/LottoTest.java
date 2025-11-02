package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import exception.ErrorCode;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoTest {

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
            .isInstanceOf(IllegalArgumentException.class);
    }

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
    @ParameterizedTest(name = " \"{0}\" to \"{1}\" ")
    @DisplayName("로또 번호가 정렬되는지 확인한다.")
    @MethodSource("provideNumbers")
    void 로또_번호_정렬_확인한다(List<Integer> numbers, List<Integer> sortedNumbers) {
        Lotto lotto = new Lotto(numbers);
        assertThat(lotto.getNumbers()).isEqualTo(sortedNumbers);
    }

    private static Stream<Arguments> provideNumbers() {
        return Stream.of(
            Arguments.of(
                List.of(8, 4, 6, 3, 2, 1), List.of(1, 2, 3, 4, 6, 8)
            ),
            Arguments.of(
                List.of(6, 5, 4, 3, 2, 1), List.of(1, 2, 3, 4, 5, 6)
            )
        );
    }

    @ParameterizedTest(name = "\"{0}\"")
    @DisplayName("로또 번호는 1에서 45까지의 숫자만 허용되는지 확인한다.")
    @MethodSource("provideNumberOverRange")
    void 범위_초과하는_번호가_입력되면_예외가_발생한다(String description, List<Integer> numbers) {
        assertThatThrownBy(() -> new Lotto(numbers))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage(ErrorCode.OVER_NUMBER_RANGE.getMessage());
    }

    private static Stream<Arguments> provideNumberOverRange() {
        return Stream.of(
            // Arguments.of( [첫 번째 인자], [두 번째 인자] )
            Arguments.of(
                "범위 초과값 (46) 포함",             // {0} : 테스트 이름이 될 설명
                List.of(1, 2, 3, 4, 5, 46)      // {1} : 테스트 로직에 사용될 리스트
            ),
            Arguments.of(
                "범위 초과값 (46) 여러 개 포함",       // {0}
                List.of(41, 42, 43, 44, 45, 46) // {1}
            )
        );
    }

}
