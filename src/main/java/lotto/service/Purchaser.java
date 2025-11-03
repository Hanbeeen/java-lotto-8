package lotto.service;

import lotto.domain.Lotto;
import lotto.support.ErrorMessages;

import java.util.List;

import static lotto.support.Constants.PRICE_PER_TICKET;

public final class Purchaser {

    private final LottoGenerator generator;

    public Purchaser(LottoGenerator generator) {
        this.generator = generator;
    }

    public int getTicketCount(long money) {
        if (money <= 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_MONEY_RANGE.message());
        }
        if (money % PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_MONEY_UNIT.message());
        }
        return (int) (money / PRICE_PER_TICKET);
    }

    public List<Lotto> purchase(long money) {
        int count = getTicketCount(money);
        return generator.generateLottoes(count);
    }
}