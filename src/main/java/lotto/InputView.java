package lotto;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private final InputParser inputParser;

    public InputView(InputParser inputParser) {
        this.inputParser = inputParser;
    }

    public int readAmountPaid() {
        System.out.println("구입금액을 입력해 주세요.");
        String amountPaidInput = Console.readLine();

        return inputParser.parseAmountPaid(amountPaidInput);
    }
}
