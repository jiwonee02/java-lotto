package main.java.lotto;

import main.java.lotto.io.InputView;
import main.java.lotto.io.OutputView;
import main.java.lotto.service.LottoService;
import java.util.List;

public class App {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();


    public void run() {
        int amount = lottoService.readPurchaseAmount(inputView);
        List<List<Integer>> issuedLottos = lottoService.issueLottos(amount);

        outputView.printLottos(issuedLottos);

        List<Integer> winningNumbers = lottoService.readWinningNumbers(inputView);
        int bonusNumber = lottoService.readBonusNumber(inputView, winningNumbers);

        var result = lottoService.calculateResult(issuedLottos, winningNumbers, bonusNumber);

        // 🔹 수익률 계산
        double profitRate = lottoService.calculateProfitRate(result, amount);

        // 🔹 3개의 인자 전달
        outputView.printStatistics(result, amount, profitRate);
    }
}
