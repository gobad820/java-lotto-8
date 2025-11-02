package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import exception.ErrorCode;
import java.util.ArrayList;
import java.util.List;

public class LottoTicket {

    private final Integer rowNumber;
    private final List<Lotto> lottoRows;

    public LottoTicket(Integer rowNums) {
        filterRowNumbers(rowNums);
        this.rowNumber = rowNums;
        this.lottoRows = new ArrayList<>();
    }

    public void addLottoRows() {
        for (int i = 0; i < rowNumber; i++) {
            lottoRows.add(new Lotto(generateRandomNumbers()));
        }
    }

    private List<Integer> generateRandomNumbers() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }

    private void filterRowNumbers(Integer rowNumber){
        if(rowNumber <= 0){
            throw ErrorCode.ZERO_OR_NEGATIVE_TICKET.toException();
        }
    }

    public Integer getRowNumber() {
        return rowNumber;
    }

    public List<Lotto> getLottoRows() {
        return new ArrayList<>(this.lottoRows);
    }
}
