package main.java.lotto.util;

import java.util.*;

import static main.java.lotto.core.Constants.*;
import static main.java.lotto.core.Errors.*;

public class Validation {

    public static int parsePurchaseAmount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(PURCHASE_FORMAT);
        }
        int amount;
        try {
            amount = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PURCHASE_FORMAT);
        }
        if (amount <= 0) {
            throw new IllegalArgumentException(PURCHASE_FORMAT);
        }
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(PURCHASE_UNIT);
        }
        return amount;
    }

    public static List<Integer> parseWinningNumbers(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(WINNING_FORMAT);
        }
        String[] tokens = input.split(",");
        if (tokens.length != LOTTO_SIZE) {
            throw new IllegalArgumentException(WINNING_COUNT);
        }
        Set<Integer> numbers = new LinkedHashSet<>();
        for (String token : tokens) {
            String t = token.trim();
            if (t.isEmpty()) {
                throw new IllegalArgumentException(WINNING_FORMAT);
            }
            int num;
            try {
                num = Integer.parseInt(t);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(WINNING_FORMAT);
            }
            if (num < MIN_NUMBER || num > MAX_NUMBER) {
                throw new IllegalArgumentException(LOTTO_RANGE);
            }
            if (!numbers.add(num)) {
                throw new IllegalArgumentException(WINNING_DUP);
            }
        }
        return new ArrayList<>(numbers);
    }

    public static int parseBonusNumber(String input, List<Integer> winningNumbers) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(BONUS_FORMAT);
        }
        String t = input.trim();
        if (t.contains(",")) {
            throw new IllegalArgumentException(BONUS_FORMAT);
        }
        int num;
        try {
            num = Integer.parseInt(t);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(BONUS_FORMAT);
        }
        if (num < MIN_NUMBER || num > MAX_NUMBER) {
            throw new IllegalArgumentException(BONUS_RANGE);
        }
        if (winningNumbers.contains(num)) {
            throw new IllegalArgumentException(BONUS_DUP);
        }
        return num;
    }
}
