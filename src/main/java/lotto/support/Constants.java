package lotto.support;

public class Constants {
    private Constants() {}

    public static final int PRICE_PER_TICKET = 1_000;
    public static final int LOTTO_SIZE = 6;
    public static final int MIN_NUMBER = 1;
    public static final int MAX_NUMBER = 45;

    public static final long PRIZE_FIRST  = 2_000_000_000L;
    public static final long PRIZE_SECOND = 30_000_000L;
    public static final long PRIZE_THIRD  = 1_500_000L;
    public static final long PRIZE_FOURTH = 50_000L;
    public static final long PRIZE_FIFTH  = 5_000L;

    public static final String HEADING_STATISTICS = "당첨 통계";
    public static final String HEADING_SEPARATOR  = "---";

    public static final String RESULT_3_MATCH          = "3개 일치 (5,000원) - %d개";
    public static final String RESULT_4_MATCH          = "4개 일치 (50,000원) - %d개";
    public static final String RESULT_5_MATCH          = "5개 일치 (1,500,000원) - %d개";
    public static final String RESULT_5_BONUS_MATCH    = "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개";
    public static final String RESULT_6_MATCH          = "6개 일치 (2,000,000,000원) - %d개";

    public static final String MESSAGE_PURCHASE_COUNT  = "%d개를 구매했습니다.";
    public static final String MESSAGE_ROI           = "총 수익률은 %s입니다.";
}
