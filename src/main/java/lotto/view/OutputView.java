package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningStatistics;
import lotto.support.ErrorMessages;
import lotto.support.Messages;

import java.util.List;

public final class OutputView {

    public void printPurchased(List<Lotto> tickets) {
        System.out.printf((Messages.MESSAGE_PURCHASE_COUNT) + "%n", tickets.size());
        for (Lotto lotto : tickets) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatistics(WinningStatistics stats) {
        System.out.println();
        System.out.println(Messages.HEADING_STATISTICS);
        System.out.println(Messages.HEADING_SEPARATOR);

        System.out.printf((Messages.RESULT_3_MATCH) + "%n",       stats.getCount(Rank.FIFTH));
        System.out.printf((Messages.RESULT_4_MATCH) + "%n",       stats.getCount(Rank.FOURTH));
        System.out.printf((Messages.RESULT_5_MATCH) + "%n",       stats.getCount(Rank.THIRD));
        System.out.printf((Messages.RESULT_5_BONUS_MATCH) + "%n", stats.getCount(Rank.SECOND));
        System.out.printf((Messages.RESULT_6_MATCH) + "%n",       stats.getCount(Rank.FIRST));

        System.out.printf((Messages.MESSAGE_ROI) + "%n", stats.formatRoiPercent());
    }

    public void printError(String message) {
        if (message == null || message.isBlank()) {
            System.out.println(ErrorMessages.PREFIX + ErrorMessages.INVALID_INPUT.message());
            return;
        }
        if (message.startsWith(ErrorMessages.PREFIX)) {
            System.out.println(message);
            return;
        }
        System.out.println(ErrorMessages.PREFIX + message);
    }
}