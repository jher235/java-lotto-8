package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.dto.Lottos;

public class LottoView {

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

    private int getAmountLogic(){
        int amount = ioHandler.getAmount();
        lottoInputValidator.validateAmount(amount);
        return amount;
    }



}
