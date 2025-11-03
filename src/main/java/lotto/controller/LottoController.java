package lotto.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lotto.domain.LottoMachine;
import lotto.domain.LottoResult;
import lotto.domain.LottoTicket;
import lotto.domain.Money;
import lotto.domain.NumberMatcher;
import lotto.domain.Rank;
import lotto.domain.WinningNumber;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    public void run() {
        Money money = createMoney();

        LottoTicket ticket = buyLottoTicket(money);
        OutputView.printUserLottoList(ticket.getLottoRows());

        WinningNumber winningNumber = creatWinningNumber();

        NumberMatcher numberMatcher = new NumberMatcher();

        Map<Rank, Integer> ranks = ticket.calculateStatistics(winningNumber);

        LottoResult lottoResult = new LottoResult(ranks, money.getAmount());
        printWinningResult(lottoResult);
    }

    private static Money createMoney() {
        return new Money(InputView.readPurchaseAmount());
    }


    private static LottoTicket buyLottoTicket(Money money) {
        LottoMachine lottoMachine = new LottoMachine();
        return lottoMachine.issue(money);
    }

    private static WinningNumber creatWinningNumber() {
        List<Integer> winningNumbers = new ArrayList<>(InputView.readWinningNumbers());
        winningNumbers.add(InputView.readBonusNumber());
        return new WinningNumber(winningNumbers);
    }

    private static void printWinningResult(LottoResult lottoResult) {
        OutputView.printWinningList(lottoResult.getStatistics());
        OutputView.printPrizes(lottoResult.calculateProfit());
    }
}
