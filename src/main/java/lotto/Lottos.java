package lotto;

import java.util.List;

public class Lottos {
    private final List<Lotto> lottos;
    private final int quantity;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
        this.quantity = lottos.size();
    }

    public int getQuantity() {
        return quantity;
    }
}
