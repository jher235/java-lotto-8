package lotto.view;


import lotto.dto.Lottos;

public interface IOHandler {

    int getAmount();
    void renderLottos(Lottos lottos);
    String getMainWinningNumbers();
    int getBonusWinningNumber();
}
