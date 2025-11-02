package lotto;

public class LottoMachineController {

    private final InputView inputView;
    private final LottoMachine lottoMachine;

    public LottoMachineController(InputView inputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        int amountPaid = inputView.readAmountPaid();
        Lottos lottos = lottoMachine.createLottos(amountPaid);
    }
}
