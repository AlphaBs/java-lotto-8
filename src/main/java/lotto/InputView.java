package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.Money;

public class InputView {
    private final PrintStream promptStream;

    public InputView(PrintStream promptStream) {
        this.promptStream = promptStream;
    }

    public Money inputPurchaseAmount() {
        promptStream.println("구입금액을 입력해 주세요.");
        String line = Console.readLine();
        promptStream.println();

        int amount = parseInt(line);
        return Money.won(amount);
    }

    public List<Integer> inputWinningNumbers() {
        promptStream.println("당첨 번호를 입력해 주세요.");
        String line = Console.readLine();
        promptStream.println();

        String[] parts = line.split(",");

        List<Integer> numbers = new ArrayList<>();
        for (String part : parts) {
            numbers.add(parseInt(part));
        }

        return numbers;
    }

    public int inputBonusNumber() {
        promptStream.println("보너스 번호를 입력해 주세요.");
        String line = Console.readLine();
        promptStream.println();

        return parseInt(line);
    }

    private int parseInt(String input) {
        try {
            return Integer.parseInt(input);
        }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 정수를 입력해 주세요.");
        }
    }
}
