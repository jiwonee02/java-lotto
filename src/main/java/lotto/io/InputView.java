package main.java.lotto.io;

import java.util.Scanner;

public class InputView {
    private final Scanner scanner = new Scanner(System.in);

    public String readPurchaseAmount() {
        System.out.println("구입 금액을 입력해 주세요.");
        return scanner.nextLine();
    }

    public String readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        return scanner.nextLine();
    }

    public String readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        return scanner.nextLine();
    }
}
