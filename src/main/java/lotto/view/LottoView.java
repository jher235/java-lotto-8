package lotto.view;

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

    public int getAmountLogic(){
        int amount = ioHandler.getAmount();
        lottoInputValidator.validateAmount(amount);
        return amount;
    }

    public int getAmount(){
        return failHandler.handle(this::getAmountLogic);
    }

}
