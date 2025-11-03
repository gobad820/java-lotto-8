package lotto.exception;

public enum ErrorCode {

    DUPLICATED_BALL_NUMBER("중복된 번호는 나올 수 없습니다."),
    ZERO_OR_NEGATIVE_TICKET("로또 행은 음수 또는 0이 될 수 없습니다."),
    ZERO_OR_NEGATIVE_NUMBER("로또 번호는 음수 또는 0이 될 수 없습니다."),
    OVER_NUMBER_RANGE("1에서 45까지의 숫자만 허용됩니다."),
    NOT_INTEGER_NUMBER("정수가 아닌 수는 허용되지 않습니다."),
    WRONG_BALL_SIZE("로또 번호는 6개여야 합니다."),
    NOT_MULTIPLE_OF_A_THOUSAND("입력 금액은 1000의 배수여야 합니다."),
    ZERO_OR_NEGATIVE_MONEY("입금 금액은 음수 또는 0이 될 수 없습니다."),
    WRONG_WINNING_BALL_SIZE("당첨 공의 개수는 7개입니다."),
    INVALID_INPUT_FORMAT("구매 금액은 숫자로만 이루어져야 합니다."),
    EMPTY_INPUT("입력값은 공백이 될 수 없습니다."),
    NOT_NUMERIC(
        "해당 입력은 숫자만 올 수 있습니다");
    private final String message;
    private static final String errorHeader = "[ERROR] ";

    ErrorCode(String message) {
        this.message = errorHeader + message;
    }

    public String getMessage() {
        return message;
    }

    public IllegalArgumentException toException() {
        return new IllegalArgumentException(this.message);
    }
}
