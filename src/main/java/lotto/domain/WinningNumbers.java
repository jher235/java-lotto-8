package lotto.domain;

import java.util.Set;

public class WinningNumbers {

    private final Set<Integer> mainNumbers;
    private final int bonusNumber;

    public WinningNumbers(Set<Integer> mainNumbers, int bonusNumber){
        this.mainNumbers = mainNumbers;
        this.bonusNumber = bonusNumber;
    }

    public static WinningNumbers create(Set<Integer> mainNumbers, int bonusNumber){
        return new WinningNumbers(mainNumbers, bonusNumber);
    }

}
