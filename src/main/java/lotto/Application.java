package lotto;

public class Application {
    public static void main(String[] args) {
        InputParser inputParser = new InputParser();
        InputView inputView = new InputView(inputParser);
        LottoMachine lottoMachine = new LottoMachine();
        LottoMachineController lottoMachineController = new LottoMachineController(
                inputView,
                lottoMachine);

        lottoMachineController.run();
    }
}
