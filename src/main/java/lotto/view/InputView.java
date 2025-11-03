package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.support.ErrorMessages;

import java.util.ArrayList;
import java.util.List;

public final class InputView {

    private static final String INPUT_MONEY = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS = "보너스 번호를 입력해 주세요.";

    public long readPurchaseAmount() {
        System.out.println(INPUT_MONEY);
        String line = Console.readLine();
        return parseLong(line);
    }

    public List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println(INPUT_WINNING);
        String line = Console.readLine();
        return parseCommaSeparatedInts(line);
    }

    public int readBonusNumber() {
        System.out.println();
        System.out.println(INPUT_BONUS);
        String line = Console.readLine();
        return parseInt(line);
    }

    public void close() {
        Console.close();
    }

    private long parseLong(String text) {
        try {
            return Long.parseLong(text.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_INPUT.message());
        }
    }

    private int parseInt(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_INPUT.message());
        }
    }

    private List<Integer> parseCommaSeparatedInts(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_INPUT.message());
        }
        String[] tokens = text.split(",");
        List<Integer> numbers = new ArrayList<>(tokens.length);
        try {
            for (String token : tokens) {
                numbers.add(Integer.parseInt(token.trim()));
            }
        } catch (Exception e) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_INPUT.message());
        }
        return numbers;
    }
}