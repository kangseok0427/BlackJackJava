import java.util.Random;

public class Dealer extends Player {
    private static final int HIT_THRESHOLD = 17;
    private static final double CRAZY_CHANCE = 0.15; // 15% 확률로 이상한 판단
    private Random random;
    private String lastAction;

    public Dealer() {
        super("딜러", Integer.MAX_VALUE);
        this.random = new Random();
        this.lastAction = "";
    }

    public boolean shouldHit() {
        int total = hand.getTotal();
        boolean goesCrazy = random.nextDouble() < CRAZY_CHANCE;

        if (goesCrazy) {
            // 정상 판단 반대로
            if (total < HIT_THRESHOLD) {
                lastAction = "😵 딜러가 갑자기 스탠드! (이상행동)";
                return false;
            } else {
                lastAction = "😵 딜러가 갑자기 히트! (이상행동)";
                return true;
            }
        }

        lastAction = total < HIT_THRESHOLD ? "딜러 히트" : "딜러 스탠드";
        return total < HIT_THRESHOLD;
    }

    public String getLastAction() { return lastAction; }

    // 딜러 첫 번째 카드만 공개
    public Card getVisibleCard() {
        return hand.getCards().isEmpty() ? null : hand.getCards().get(0);
    }
}
