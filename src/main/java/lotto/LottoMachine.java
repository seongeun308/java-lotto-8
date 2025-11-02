package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.stream.IntStream;

public class LottoMachine {

    public Lottos createLottos(int amountPaid) {
        if (amountPaid % 1000 != 0) {
            throw new IllegalArgumentException();
        }

        int quantity = amountPaid / 1000;
        List<Lotto> lottos = IntStream.range(0, quantity)
                .mapToObj(i -> createLotto())
                .toList();

        return new Lottos(lottos);
    }

    private Lotto createLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }
}
