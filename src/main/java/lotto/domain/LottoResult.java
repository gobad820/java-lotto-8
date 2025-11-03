package lotto.domain;

import java.text.DecimalFormat;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Integer> statistics;
    private final int purchaseAmount;

    public LottoResult(Map<Rank, Integer> statistics, int purchaseAmount) {
        this.statistics = statistics;
        this.purchaseAmount = purchaseAmount;
    }

    public Map<Rank, Integer> getStatistics() {
        return statistics;
    }

    private String getFormattedProfitRate(double profit) {
        DecimalFormat df = new DecimalFormat("#,##0.0");
        return df.format(profit);
    }

    public String calculateProfit() {
        int allPrize = calculateAllPrize();
        return getFormattedProfitRate((double) allPrize / purchaseAmount * 100);
    }


    private int calculateAllPrize() {
        return statistics.entrySet()
            .stream()
            .mapToInt(e -> e.getKey().getPrize() * e.getValue())
            .sum();
    }

}
