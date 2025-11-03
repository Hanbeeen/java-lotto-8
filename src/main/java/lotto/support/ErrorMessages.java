package lotto.support;

public enum ErrorMessages {
    INVALID_MONEY_RANGE("구입 금액은 양의 정수여야 합니다."),
    INVALID_MONEY_UNIT("구입 금액은 1,000원 단위여야 합니다."),
    INVALID_LOTTO_SIZE("로또 번호는 6개여야 합니다."),
    INVALID_NUMBER_RANGE("로또 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_NUMBER("로또 번호는 중복될 수 없습니다."),
    DUPLICATE_BONUS("보너스 번호는 당첨 번호와 중복될 수 없습니다."),
    INVALID_INPUT("입력 형식이 올바르지 않습니다."),
    INVALID_LOTTO_AMOUNT("발행 수량은 1장 이상이어야 합니다.");

    public static final String PREFIX = "[ERROR] ";
    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }

    public String message() {
        return PREFIX + message;
    }
}
