package lotto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    private final InputParser inputParser = new InputParser();

    @Test
    void 로또_금액이_음수면_IllegalArgumentException_발생() {
        assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid("-1"));
    }

    @Test
    void 로또_금액이_숫자가_아니면_IllegalArgumentException_발생() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid("a")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid("/")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid("\n")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid(" ")),
                () -> assertThrows(IllegalArgumentException.class, () -> inputParser.parseAmountPaid(""))
        );
    }

    @Test
    void 로또_금액이_양수면_금액_반환() {
        int parsed = assertDoesNotThrow(() -> inputParser.parseAmountPaid("1000"));
        assertEquals(1000, parsed);
    }
}