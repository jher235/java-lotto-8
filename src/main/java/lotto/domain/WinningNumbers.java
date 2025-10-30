package lotto.domain;

import java.util.Set;

public class WinningNumbers {

    private final Set<Integer> numbers;
    private final int bonusNumber;

    public WinningNumbers(Set<Integer> numbers, int bonusNumber){
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

}
