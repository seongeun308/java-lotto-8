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

    @Override
    public String toString() {
        List<String> result = lottos.stream()
                .map(Lotto::toString)
                .toList();
        return String.join("\n", result);
    }
}
