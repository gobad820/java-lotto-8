package exception;

public enum ErrorCode {

    DUPLICATED_BALL_NUMBER("중복된 번호는 나올 수 없습니다."),
    ZERO_OR_NEGATIVE_TICKET("로또 행은 음수 또는 0이 될 수 없습니다."),
    ZERO_OR_NEGATIVE_NUMBER("로또 번호는 음수 또는 0이 될 수 없습니다."),
    OVER_NUMBER_RANGE("1에서 45까지의 숫자만 허용됩니다."),
    NOT_INTEGER_NUMBER("정수가 아닌 수는 허용되지 않습니다."),
    WRONG_BALL_SIZE("로또 번호는 6개여야 합니다.");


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
