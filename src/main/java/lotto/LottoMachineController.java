package lotto;

import java.util.Map;

public class LottoMachineController {

    private final InputView inputView;
    private final LottoMachine lottoMachine;
    private final OutputView outputView;

    public LottoMachineController(InputView inputView,
                                  LottoMachine lottoMachine,
                                  OutputView outputView) {
        this.inputView = inputView;
        this.lottoMachine = lottoMachine;
        this.outputView = outputView;
    }

    public void run() {
        int amountPaid = inputView.readAmountPaid();
        Lottos lottos = lottoMachine.createLottos(amountPaid);

        outputView.printQuantity(lottos.getQuantity());
        System.out.println();
        outputView.printLottos(lottos);
        System.out.println();

        int[] winningNumbers = inputView.readWinningNumbers();
        int bonusNumber = inputView.readBonusNumber();

        Map<LottoRank, Integer> winningResults = lottoMachine.calculateWinning(lottos, winningNumbers, bonusNumber);
        outputView.printResult(winningResults);
    }
}
