package lotto.view;


import camp.nextstep.edu.missionutils.Console;
import lotto.exception.ErrorMessage;

public class IOConsoleHandler implements IOHandler {

    @Override
    public int getAmount() {
        System.out.println(Message.REQUEST_AMOUNT_MESSAGE.getDisplayText());
        try {
            return Integer.parseInt(Console.readLine());
        }catch (NumberFormatException e){
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT.getMessage());
        }
    }
}
