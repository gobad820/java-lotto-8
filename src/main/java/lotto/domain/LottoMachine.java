package lotto.domain;

import lotto.exception.ErrorCode;

public class LottoMachine {

    public LottoTicket issue(Money money) {
        int rowNumber = getRowNumber(money);
        validatePositive(rowNumber);
        return new LottoTicket(rowNumber);
    }

    private static int getRowNumber(Money money) {
        return money.getAmount() / 1000;
    }

    private static void validatePositive(int rowNumber) {
        if (rowNumber <= 0) {
            throw ErrorCode.ZERO_OR_NEGATIVE_MONEY.toException();
        }
    }
}
