package lotto;

import java.io.PrintStream;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoGameResult;
import lotto.domain.LottoRank;
import lotto.domain.LottoStore;

public class OutputView {
    private final PrintStream output;

    public OutputView(PrintStream output) {
        this.output = output;
    }

    public void printLottoPurchaseResult(List<Lotto> lottos) {
        output.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            output.println(lotto);
        }
        output.println();
    }

    public void printLottoGameResult(LottoGameResult gameResult) {
        output.println("당첨 통계\n---");

        for (LottoRank rank : LottoRank.values()) {
            if (rank == LottoRank.MISS) {
                continue;
            }
            System.out.println(rank + " - " + gameResult.countByRank(rank) + "개");
        }
        
        double rateOfReturn = gameResult.calculateRateOfReturn(LottoStore.LOTTO_PRICE);
        String percent = String.format("%,.1f", rateOfReturn * 100);
        output.println("총 수익률은 " + percent + "%입니다.");
    }

    public void printException(Exception exception) {
        output.println(exception.getMessage());
    }
}
