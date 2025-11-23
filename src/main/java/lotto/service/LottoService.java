package main.java.lotto.service;

import main.java.lotto.domain.Lotto;
import main.java.lotto.domain.Rank;
import main.java.lotto.io.InputView;
import main.java.lotto.util.Validation;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static main.java.lotto.core.Constants.*;

public class LottoService {

    public int readPurchaseAmount(InputView inputView) {
        String input = inputView.readPurchaseAmount();
        return Validation.parsePurchaseAmount(input);
    }

    public List<List<Integer>> issueLottos(int amount) {
        int count = amount / LOTTO_PRICE;
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            List<Integer> numbers = generateRandomLotto();
            Collections.sort(numbers);
            result.add(numbers);
        }
        return result;
    }

    private List<Integer> generateRandomLotto() {
        List<Integer> pool = IntStream.rangeClosed(1, 45)
                .boxed()
                .collect(Collectors.toList());
        Collections.shuffle(pool);
        return new ArrayList<>(pool.subList(0, 6));
    }

    public List<Integer> readWinningNumbers(InputView inputView) {
        String input = inputView.readWinningNumbers();
        return Validation.parseWinningNumbers(input);
    }

    public int readBonusNumber(InputView inputView, List<Integer> winningNumbers) {
        String input = inputView.readBonusNumber();
        return Validation.parseBonusNumber(input, winningNumbers);
    }

    public Map<Rank, Integer> calculateResult(List<List<Integer>> issuedLottos,
                                              List<Integer> winningNumbers,
                                              int bonusNumber) {

        Set<Integer> winningSet = new HashSet<>(winningNumbers);
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }

        for (List<Integer> nums : issuedLottos) {
            Lotto lotto = new Lotto(nums);
            int matchCount = lotto.countMatch(winningSet);
            boolean bonusMatch = lotto.contains(bonusNumber);

            Rank rank = Rank.of(matchCount, bonusMatch);
            result.put(rank, result.get(rank) + 1);
        }
        return result;
    }

    public double calculateProfitRate(Map<Rank, Integer> result, int purchaseAmount) {
        long totalPrize = 0;
        for (Rank rank : Rank.values()) {
            if (rank == Rank.MISS) continue;
            totalPrize += (long) result.get(rank) * rank.getPrize();
        }

        double rate = (double) totalPrize / purchaseAmount * 100.0;
        return Math.round(rate * 10) / 10.0;  // 소수 둘째 자리에서 반올림 → 첫째 자리까지
    }
}
