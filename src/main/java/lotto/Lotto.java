package lotto;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    public static final int NUMBERS = 6;
    public static final int MIN_NUMBER = 1;
    public static final int MAX_NUMBER = 45;

    public static void validateNumbers(List<Integer> numbers) {
        if (numbers.size() != NUMBERS) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        for (int number : numbers) {
            validateNumber(number);
        }

        Set<Integer> numberSet = new HashSet<>(numbers);
        if (numberSet.size() != NUMBERS) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    private static void validateNumber(int number) {
        if (number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 사이의 숫자이여야 합니다.");
        }
    }

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validateNumbers(numbers);
        this.numbers = numbers;
    }

    public int countMatchedNumbers(List<Integer> compareNumbers) {
        int count = 0;
        for (int number : compareNumbers) {
            if (hasNumber(number)) {
                count++;
            }
        }
        return count;
    }

    public boolean hasNumber(int number) {
        return numbers.contains(number);
    }

    @Override
    public String toString() {
        String[] items = numbers.stream()
            .sorted()
            .map(Object::toString)
            .toArray(String[]::new);

        String middle = String.join(",", items);
        return "[" + middle + "]";
    }
}
