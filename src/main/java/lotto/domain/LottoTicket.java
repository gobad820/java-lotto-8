package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.exception.ErrorCode;

public class LottoTicket {

    private static final int BALL_START_NUMBER = 1;
    private static final int BALL_END_NUMBER = 45;
    private static final int BALL_COUNT = 6;

    private final Integer rowNumber;
    private final List<Lotto> lottoRows;

    public LottoTicket(Integer rowNums) {
        filterRowNumbers(rowNums);
        this.rowNumber = rowNums;
        this.lottoRows = new ArrayList<>();
        addLottoRows();
    }

    public void addLottoRows() {
        for (int i = 0; i < rowNumber; i++) {
            lottoRows.add(new Lotto(generateRandomNumbers()));
        }
    }

    private List<Integer> generateRandomNumbers() {
        return Randoms.pickUniqueNumbersInRange(BALL_START_NUMBER, BALL_END_NUMBER, BALL_COUNT);
    }

    private void filterRowNumbers(Integer rowNumber) {
        if (rowNumber <= 0) {
            throw ErrorCode.ZERO_OR_NEGATIVE_TICKET.toException();
        }
    }

    public List<Lotto> getLottoRows() {
        return new ArrayList<>(this.lottoRows);
    }

    public Map<Rank, Integer> calculateStatistics(WinningNumber winningNumber) {
        NumberMatcher numberMatcher = new NumberMatcher();
        Map<Rank, Integer> statistics = initializeStatisticsMap();

        for (Lotto lotto : this.lottoRows) {
            Rank rank = numberMatcher.match(lotto, winningNumber);
            statistics.put(rank, statistics.get(rank) + 1);
        }
        return statistics;
    }

    private Map<Rank, Integer> initializeStatisticsMap() {
        Map<Rank, Integer> statistics = new HashMap<>();
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }
        return statistics;
    }
}
