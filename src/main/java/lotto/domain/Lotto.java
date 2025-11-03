package lotto.domain;

import lotto.exception.ErrorCode;
import java.util.ArrayList;
import java.util.List;

public class Lotto {

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = sortNumbers(numbers);
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }

    private List<Integer> sortNumbers(List<Integer> numbers) {
        return numbers.stream().sorted().toList();
    }

    private void validate(List<Integer> numbers) {
        validateZeroOrNegativeNumber(numbers);
        validateSizeOfNumber(numbers);
        validateDuplicatedNumber(numbers);
        validateOverRange(numbers);
    }

    private void validateOverRange(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number > 45) {
                throw ErrorCode.OVER_NUMBER_RANGE.toException();
            }
        }
    }

    private void validateDuplicatedNumber(List<Integer> numbers) {
        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i).equals(numbers.get(i - 1))) {
                throw ErrorCode.DUPLICATED_BALL_NUMBER.toException();
            }
        }
    }

    private void validateSizeOfNumber(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw ErrorCode.WRONG_BALL_SIZE.toException();
        }
    }

    // TODO: 추가 기능 구현
    private void validateZeroOrNegativeNumber(List<Integer> numbers) {
        for (Integer num : numbers) {
            if (num <= 0) {
                throw ErrorCode.ZERO_OR_NEGATIVE_NUMBER.toException();
            }
        }
    }

    @Override
    public String toString() {
        return getNumbers().toString();
    }
}
