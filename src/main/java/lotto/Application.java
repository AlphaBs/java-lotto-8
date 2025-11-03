package lotto;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoGame;
import lotto.domain.LottoGameResult;
import lotto.domain.LottoStore;
import lotto.domain.Money;
import lotto.domain.generator.RandomLottoGenerator;

public class Application {
    public static void main(String[] args) {
        InputView input = new InputView(System.out);
        OutputView output = new OutputView(System.out);

        try {
            LottoGame game = new LottoGame();
            LottoStore store = new LottoStore(game, new RandomLottoGenerator());

            Money amount = input.inputPurchaseAmount();
            List<Lotto> lottos = store.purchase(amount);
            output.printLottoPurchaseResult(lottos);

            List<Integer> winningNumbers = input.inputWinningNumbers();
            int bonusNumber = input.inputBonusNumber();

            LottoGameResult result = game.draw(winningNumbers, bonusNumber);
            output.printLottoGameResult(result);
        }
        catch (Exception e) {
            output.printException(e);
        }
    }
}
