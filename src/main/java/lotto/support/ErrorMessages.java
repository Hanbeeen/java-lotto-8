package lotto.support;

public class ErrorMessages {
    public static final String INVALID_MONEY_RANGE  = "[ERROR] 구입 금액은 양의 정수여야 합니다.";
    public static final String INVALID_MONEY_UNIT   = "[ERROR] 구입 금액은 1,000원 단위여야 합니다.";
    public static final String INVALID_LOTTO_SIZE   = "[ERROR] 로또 번호는 6개여야 합니다.";
    public static final String INVALID_NUMBER_RANGE = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.";
    public static final String DUPLICATE_NUMBER     = "[ERROR] 로또 번호는 중복될 수 없습니다.";
    public static final String DUPLICATE_BONUS      = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    public static final String INVALID_INPUT        = "[ERROR] 입력 형식이 올바르지 않습니다.";

    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
