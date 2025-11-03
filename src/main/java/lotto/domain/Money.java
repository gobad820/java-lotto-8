package lotto.domain;

import lotto.exception.ErrorCode;

public class Money {

    private final int amount;

    public Money(int amount) {
        validatePositive(amount);
        validateMultipleOfThousand(amount);
        this.amount = amount;
    }

    private void validatePositive(int amount) {
        if (amount <= 0) {
            throw ErrorCode.ZERO_OR_NEGATIVE_MONEY.toException();
        }
    }

    private void validateMultipleOfThousand(int amount) {
        if (amount % 1000 != 0) {
            throw ErrorCode.NOT_MULTIPLE_OF_A_THOUSAND.toException();
        }
    }

    public int getAmount() {
        return amount;
    }
}
