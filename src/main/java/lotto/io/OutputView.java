package main.java.lotto.io;

import main.java.lotto.domain.Rank;
import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottos(List<List<Integer>> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (List<Integer> numbers : lottos) {
            System.out.println(numbers);
        }
    }

    public void printStatistics(Map<Rank, Integer> result, int purchaseAmount, double profitRate) {
        System.out.println("당첨 통계");
        System.out.println("---");

        System.out.println("3개 일치 (5,000원) - " + result.getOrDefault(Rank.FIFTH, 0) + "개");
        System.out.println("4개 일치 (50,000원) - " + result.getOrDefault(Rank.FOURTH, 0) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + result.getOrDefault(Rank.THIRD, 0) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result.getOrDefault(Rank.SECOND, 0) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + result.getOrDefault(Rank.FIRST, 0) + "개");

        System.out.printf("총 수익률은 %.1f%%입니다.%n", profitRate);
    }
}
