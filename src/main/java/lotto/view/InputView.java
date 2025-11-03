package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.exception.ErrorCode;
import java.util.Arrays;
import java.util.List;

public class InputView {

    private final static String PURCHASE_INPUT_DIALOGUE = "구입금액을 입력해 주세요.";
    private final static String READ_NUMBER_DIALOGUE = "당첨 번호를 입력해 주세요.";
    private final static String READ_BONUS_NUMBER_DIALOGUE = "보너스 번호를 입력해 주세요.";

    public static Integer readPurchaseAmount() {
        while (true) {
            try {
                System.out.println();
                System.out.println(PURCHASE_INPUT_DIALOGUE);
                String input = Console.readLine();
                validateNotEmpty(input);
                validateNumeric(input);
                validatePositive(input);
                int amount = Integer.parseInt(input);
                validateMultipleOfThousand(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }


    public static List<Integer> readWinningNumbers() {
        while (true) {
            try {
                System.out.println();
                System.out.println(READ_NUMBER_DIALOGUE);
                String input = Console.readLine();
                validateNotEmpty(input);
                validateNumeric(input);
                return parseToList(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static Integer readBonusNumber() {
        while (true) {
            try {
                System.out.println();
                System.out.println(READ_BONUS_NUMBER_DIALOGUE);
                String input = Console.readLine();
                validateNotEmpty(input);
                validateSingleNumber(input);
                validatePositive(input);
                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }


    private static void validateNotEmpty(String input) {
        if (input == null || input.isBlank()) {
            throw ErrorCode.EMPTY_INPUT.toException();
        }
    }

    private static void validateSingleNumber(String input) {
        if (!input.matches("^\\d+$")) {
            throw ErrorCode.NOT_NUMERIC.toException();
        }
    }


    private static void validateNumeric(String input) {
        if (!input.matches("^\\d+(,\\d+)*$")) {
            throw ErrorCode.INVALID_INPUT_FORMAT.toException();
        }
    }

    private static void validatePositive(String input) {
        if (input.equals("0") || input.charAt(0) == '-') {
            throw ErrorCode.ZERO_OR_NEGATIVE_MONEY.toException();
        }
    }

    private static void validateMultipleOfThousand(int amount) {
        if (amount % 1000 != 0) {
            throw ErrorCode.NOT_MULTIPLE_OF_A_THOUSAND.toException();
        }
    }

    private static List<Integer> parseToList(String input) {
        return Arrays.stream(input.split(","))
            .map(String::trim)
            .map(Integer::parseInt)
            .toList();
    }
}
