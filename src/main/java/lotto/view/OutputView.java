package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Rank;

public class OutputView {

    private static final String PRINT_LOTTO_LIST_DIALOGUE = "개를 구매했습니다.";
    private static final String PRINT_WINNING_LIST_DIALOGUE = "당첨 통계\n---";

    public static void printUserLottoList(List<Lotto> userLottos) {
        System.out.println();
        System.out.println(userLottos.size() + PRINT_LOTTO_LIST_DIALOGUE);
        userLottos.forEach(System.out::println);
    }

    public static void printWinningList(Map<Rank, Integer> ranks) {
        System.out.println();
        System.out.println(PRINT_WINNING_LIST_DIALOGUE);
        for (Rank rank : Rank.values()) {
            if (rank == Rank.NONE) {
                continue;
            }
            int count = ranks.get(rank);
            System.out.println(rank.getMessage() + " - " + count + "개");
        }
    }

    public static void printPrizes(String profitRate) {
        System.out.print("총 수익률은 " + profitRate + "%입니다.");
    }
}
