package lotto.domain;

import lotto.exception.ErrorCode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class WinningNumber {

    private static final Integer BALL_SIZE = 7;
    private static final Integer NUMBER_BALL_START = 0;
    private static final Integer NUMBER_BALL_END = 6;

    private final List<Integer> numbers;
    private final Integer bonusNumber;

    public WinningNumber(List<Integer> balls) {
        validate(balls);
        this.numbers = balls.subList(NUMBER_BALL_START, NUMBER_BALL_END);
        this.bonusNumber = balls.getLast();
    }

    private void validate(List<Integer> balls) {
        validateDulicated(balls);
        validateZeroOrNegative(balls);
        validateSize(balls);
    }

    private void validateDulicated(List<Integer> balls){
        HashSet<Integer> uniqueBalls = new HashSet<>(balls);
        if(uniqueBalls.size() != balls.size()){
            throw ErrorCode.DUPLICATED_BALL_NUMBER.toException();
        }
    }
    private void validateZeroOrNegative(List<Integer> balls) {
        for (Integer ball : balls) {
            if (ball <= 0) {
                throw ErrorCode.ZERO_OR_NEGATIVE_NUMBER.toException();
            }
        }
    }

    private void validateSize(List<Integer> balls) {
        if (balls.size() != BALL_SIZE) {
            throw ErrorCode.WRONG_WINNING_BALL_SIZE.toException();
        }
    }


    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }

    public Integer getBonusNumber() {
        return bonusNumber;
    }
}
