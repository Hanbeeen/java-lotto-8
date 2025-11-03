package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.WinningNumbers;
import lotto.domain.WinningStatistics;

import lotto.random.LottoNumberGenerator;
import lotto.service.LottoGenerator;
import lotto.service.ResultCalculator;
import lotto.support.ErrorMessages;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

import static lotto.support.Constants.PRICE_PER_TICKET;

public final class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    private final LottoGenerator generator;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();

        LottoNumberGenerator picker = new LottoNumberGenerator();
        this.generator = new LottoGenerator(picker);
    }

    public void run() {
        try {
            long purchaseAmount = askPurchaseAmount();
            List<Lotto> tickets = purchase(purchaseAmount);
            outputView.printPurchased(tickets);

            WinningNumbers winningNumbers = askWinningNumbers();
            WinningStatistics stats = ResultCalculator.calculate(tickets, winningNumbers, purchaseAmount);

            outputView.printStatistics(stats);
        } finally {
            inputView.close();
        }
    }

    private long askPurchaseAmount() {
        while (true) {
            try {
                long money = inputView.readPurchaseAmount();
                validatePurchaseUnit(money);
                return money;
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private void validatePurchaseUnit(long money) {
        if (money <= 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_MONEY_RANGE.message());
        }
        if (money % PRICE_PER_TICKET != 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_MONEY_UNIT.message());
        }
    }

    private List<Lotto> purchase(long money) {
        int count = (int) (money / PRICE_PER_TICKET);
        return generator.generateLottoes(count);
    }

    private WinningNumbers askWinningNumbers() {
        while (true) {
            try {
                List<Integer> mains = inputView.readWinningNumbers();
                int bonus = inputView.readBonusNumber();
                return new WinningNumbers(mains, bonus);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}