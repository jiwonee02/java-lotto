package main.java.lotto.core;

public class Errors {
    public static final String PURCHASE_UNIT =
            "[ERROR] 구입 금액은 1,000원 단위여야 합니다.";
    public static final String PURCHASE_FORMAT =
            "[ERROR] 구입 금액 형식이 올바르지 않습니다.";
    public static final String WINNING_COUNT =
            "[ERROR] 당첨 번호는 6개여야 합니다.";
    public static final String WINNING_FORMAT =
            "[ERROR] 당첨 번호 형식이 올바르지 않습니다.";
    public static final String LOTTO_RANGE =
            "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.";
    public static final String WINNING_DUP =
            "[ERROR] 당첨 번호에 중복이 있습니다.";
    public static final String BONUS_FORMAT =
            "[ERROR] 보너스 번호가 올바르지 않습니다.";
    public static final String BONUS_RANGE =
            "[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.";
    public static final String BONUS_DUP =
            "[ERROR] 보너스 번호가 당첨 번호와 중복입니다.";
}
