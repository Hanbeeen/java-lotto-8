package lotto.service;

import lotto.domain.Lotto;
import lotto.random.LottoNumberGenerator;
import lotto.support.ErrorMessages;

import java.util.ArrayList;
import java.util.List;

public final class LottoGenerator {

    private final LottoNumberGenerator generator;

    public LottoGenerator(LottoNumberGenerator generator) {
        this.generator = generator;
    }

    public Lotto generateLotto() {
        return new Lotto(generator.generateUniqueLottoNumbers());
    }

    public List<Lotto> generateLottoes(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_LOTTO_AMOUNT.message());
        }
        List<Lotto> tickets = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            tickets.add(generateLotto());
        }
        return tickets;
    }
}