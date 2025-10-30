package lotto.view;

import lotto.exception.ErrorMessage;

public class LottoInputValidator {

    public void validateAmount(int amount) {
        if (amount < 1000
            || amount % 1000 != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT.getMessage());
        }
    }
}
