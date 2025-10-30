package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import lotto.domain.Lotto;
import lotto.dto.Lottos;

public class LottoService {

    private final static int LOTTO_PRICE = 1_000;

    public Lottos issueLottos(int amount){
        int lottoCount = getLottoCount(amount);
        List<Lotto> lottos = IntStream.range(0, lottoCount)
            .mapToObj(number -> createLotto())
            .toList();

        return Lottos.create(lottos);
    }

    private Lotto createLotto(){
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }

    private int getLottoCount(int amount){
        return amount / LOTTO_PRICE;
    }
}
