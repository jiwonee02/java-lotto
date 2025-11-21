package main.java.lotto.domain;

import static main.java.lotto.core.Constants.*;

public enum Rank {
    FIRST(6, false, PRIZE_FIRST),
    SECOND(5, true,  PRIZE_SECOND),
    THIRD(5, false, PRIZE_THIRD),
    FOURTH(4, false, PRIZE_FOURTH),
    FIFTH(3, false, PRIZE_FIFTH),
    MISS(0, false, 0);

    private final int matchCount;
    private final boolean bonus;
    private final long prize;

    Rank(int matchCount, boolean bonus, long prize) {
        this.matchCount = matchCount;
        this.bonus = bonus;
        this.prize = prize;
    }

    public long getPrize() {
        return prize;
    }

    public static Rank of(int matchCount, boolean bonusMatch) {
        if (matchCount == 6) return FIRST;
        if (matchCount == 5 && bonusMatch) return SECOND;
        if (matchCount == 5) return THIRD;
        if (matchCount == 4) return FOURTH;
        if (matchCount == 3) return FIFTH;
        return MISS;
    }
}
