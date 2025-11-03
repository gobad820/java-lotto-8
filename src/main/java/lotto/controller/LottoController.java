package lotto.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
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
        Money money = new Money(InputView.readPurchaseAmount());

        LottoTicket ticket = buyLottoTicket(money);
        OutputView.printUserLottoList(ticket.getLottoRows());

        WinningNumber winningNumber = creatWinningNumber();

        NumberMatcher numberMatcher = new NumberMatcher();
        Map<Rank, Integer> ranks = matchRank(ticket, numberMatcher, winningNumber);

        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);
        printWinningResult(ranks, money.getAmount());
    }

    private static void printWinningResult(Map<Rank, Integer> ranks, Integer purchaseAmount) {
        OutputView.printWinningList(ranks);
        OutputView.printPrizes(lottoResult.calculateProfit());
    }

    private static Map<Rank, Integer> matchRank(
        LottoTicket ticket, NumberMatcher numberMatcher, WinningNumber winningNumber) {
        Map<Rank, Integer> statistics = new HashMap<>();
        for (Rank rank : Rank.values()) {
            statistics.put(rank, 0);
        }
        for (Lotto lotto : ticket.getLottoRows()) {
            Rank rank = numberMatcher.match(lotto, winningNumber);
            statistics.put(rank, statistics.get(rank) + 1);
        }
        return statistics;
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

}
