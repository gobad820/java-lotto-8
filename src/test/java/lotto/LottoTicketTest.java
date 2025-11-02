package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.Randoms;
import exception.ErrorCode;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoTicketTest {

    private static final Integer BALL_NUMBER = 6;
    private static final Integer BALL_START_NUMBER = 1;
    private static final Integer BALL_END_NUMBER = 45;

    // 로또 생성 테스트
    @Nested
    @DisplayName("로또 줄 생성 테스트")
    class LottoCreationTest {

        @ParameterizedTest(name = "\"{0}\" to \"{1}\" ")
        @DisplayName("로또 한 장 생성 테스트")
        @MethodSource("provideTicket")
        void 티켓_로또_번호_생성_테스트(Integer rowNums, Integer expectedRowSize) {
            LottoTicket lottoTicket = new LottoTicket(rowNums);

            lottoTicket.addLottoRows();
            List<Lotto> lottoRows = lottoTicket.getLottoRows();

            assertThat(lottoRows).hasSize(expectedRowSize);
            assertThat(lottoRows)
                .allSatisfy(lotto -> assertThat(lotto.getNumbers()).hasSize(BALL_NUMBER));
        }

        private static Stream<Arguments> provideTicket() {
            return Stream.of(
                Arguments.of(10, 10),
                Arguments.of(1, 1)
            );
        }

        @ParameterizedTest(name = "입력 값: \"{0}\" ")
        @DisplayName("로또 입력 Row 숫자 음수일 때 예외 처리 테스트")
        @ValueSource(ints = {-1, 0, -1000, -51})
        void 티켓_범위_초과_발매_시_예외_테스트(Integer rowNums) {
            assertThatThrownBy(() -> new LottoTicket(rowNums))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorCode.ZERO_OR_NEGATIVE_TICKET.getMessage());
        }

    }

    @ParameterizedTest(name = "입력 행 수: \"{0}\"")
    @DisplayName("방어적 복사 테스트")
    @ValueSource(ints = {1, 5, 10, 152})
    void 방어적_복사_테스트(Integer rowNumber) {
        LottoTicket lottoTicket = new LottoTicket(rowNumber);

        List<Lotto> lottoRows = lottoTicket.getLottoRows();
        lottoRows.add(
            new Lotto(
                Randoms.pickUniqueNumbersInRange(BALL_START_NUMBER, BALL_END_NUMBER, BALL_NUMBER)));

        assertThat(lottoTicket.getLottoRows()).isNotEqualTo(lottoRows);
        assertThat(lottoTicket.getLottoRows()).hasSize(lottoRows.size() - 1);
    }
}
