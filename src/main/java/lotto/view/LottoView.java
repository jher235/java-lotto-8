package lotto.view;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.domain.WinningNumbers;
import lotto.dto.Lottos;

public class LottoView {

    private final static String WINNING_NUMBER_DELIMITER = ",";

    private final IOHandler ioHandler;
    private final LottoInputValidator lottoInputValidator;

    private final FailHandler failHandler;

    public LottoView(IOHandler ioHandler, LottoInputValidator lottoInputValidator,
        FailHandler failHandler) {
        this.ioHandler = ioHandler;
        this.lottoInputValidator = lottoInputValidator;
        this.failHandler = failHandler;
    }

    public int getAmount(){
        return failHandler.handle(this::getAmountLogic);
    }

    public void renderLottos(Lottos lottos){
        ioHandler.renderLottos(lottos);
    }

    public WinningNumbers getWinningNumbers(){
        return failHandler.handle(this::getWinningNumbersLogic);
    }

    private WinningNumbers getWinningNumbersLogic(){
        Set<Integer> mainWinningNumbers = getMainWinningNumbers();
        int bonusWinningNumber = ioHandler.getBonusWinningNumber();
        lottoInputValidator.validateBonusWinningNumber(mainWinningNumbers, bonusWinningNumber);
        return WinningNumbers.create(mainWinningNumbers, bonusWinningNumber);
    }

    private Set<Integer> getMainWinningNumbers(){
        String line = ioHandler.getMainWinningNumbers();
        Set<Integer> numbers = Arrays.stream(line.split(WINNING_NUMBER_DELIMITER))
            .map(String::trim)
            .map(Integer::parseInt)
            .collect(Collectors.toSet());
        lottoInputValidator.validateMainWinningNumber(numbers);
        return numbers;
    }

    private int getAmountLogic(){
        int amount = ioHandler.getAmount();
        lottoInputValidator.validateAmount(amount);
        return amount;
    }

}
