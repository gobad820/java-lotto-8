package lotto.domain;

import java.util.HashSet;

public class NumberMatcher {


    public NumberMatcher() {
    }

    public Rank match(Lotto userLotto, WinningNumber winningNumber) {
        Integer matchCount = countMatches(userLotto, winningNumber);
        boolean hasBonusNumber = checkBonusBall(userLotto, winningNumber);

        return Rank.of(matchCount, hasBonusNumber);
    }

    private Integer countMatches(Lotto lotto, WinningNumber winningNumber) {
        HashSet<Integer> winningNumbers = new HashSet<Integer>(winningNumber.getNumbers());
        return (int) lotto.getNumbers().stream().filter(winningNumbers::contains).count();
    }

    private boolean checkBonusBall(Lotto lotto, WinningNumber winningNumber) {
        return lotto.getNumbers().contains(winningNumber.getBonusNumber());
    }
}
