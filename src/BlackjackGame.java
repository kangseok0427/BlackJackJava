public class BlackjackGame {
    public enum GameState { BETTING, PLAYER_TURN, DEALER_TURN, ROUND_OVER }
    public enum Result { PLAYER_WIN, DEALER_WIN, PUSH, PLAYER_BLACKJACK }

    private Deck deck;
    private Player player;
    private Dealer dealer;
    private GameState state;
    private Result lastResult;
    private String resultMessage;

    public BlackjackGame(String playerName) {
        this.deck = new Deck();
        this.player = new Player(playerName, 1000);
        this.dealer = new Dealer();
        this.state = GameState.BETTING;
    }

    public void startRound(int betAmount) {
        player.clearHand();
        dealer.clearHand();
        player.placeBet(betAmount);

        // 초기 2장씩
        player.receiveCard(deck.draw());
        dealer.receiveCard(deck.draw());
        player.receiveCard(deck.draw());
        dealer.receiveCard(deck.draw());

        if (player.getHand().isBlackjack()) {
            state = GameState.ROUND_OVER;
            resolveRound();
        } else {
            state = GameState.PLAYER_TURN;
        }
    }

    public boolean playerHit() {
        player.receiveCard(deck.draw());
        if (player.getHand().isBust()) {
            state = GameState.ROUND_OVER;
            resolveRound();
            return false;
        }
        return true;
    }

    public void playerStand() {
        state = GameState.DEALER_TURN;
        runDealerTurn();
    }

    public void playerDoubleDown() {
        int extra = Math.min(player.getCurrentBet(), player.getBalance());
        player.placeBet(extra);
        player.receiveCard(deck.draw());
        if (!player.getHand().isBust()) runDealerTurn();
        else {
            state = GameState.ROUND_OVER;
            resolveRound();
        }
    }

    private void runDealerTurn() {
        while (dealer.shouldHit() && !dealer.getHand().isBust()) {
            dealer.receiveCard(deck.draw());
        }
        state = GameState.ROUND_OVER;
        resolveRound();
    }

    private void resolveRound() {
        int playerTotal = player.getHand().getTotal();
        int dealerTotal = dealer.getHand().getTotal();
        boolean playerBust = player.getHand().isBust();
        boolean dealerBust = dealer.getHand().isBust();
        boolean playerBJ = player.getHand().isBlackjack();

        if (playerBJ && !dealer.getHand().isBlackjack()) {
            lastResult = Result.PLAYER_BLACKJACK;
            player.winBlackjack();
            resultMessage = "🎉 블랙잭! 1.5배 획득!";
        } else if (playerBust) {
            lastResult = Result.DEALER_WIN;
            resultMessage = "💸 버스트! 딜러 승리";
        } else if (dealerBust) {
            lastResult = Result.PLAYER_WIN;
            player.winBet();
            resultMessage = "🎉 딜러 버스트! 플레이어 승리!";
        } else if (playerTotal > dealerTotal) {
            lastResult = Result.PLAYER_WIN;
            player.winBet();
            resultMessage = "🎉 플레이어 승리! (" + playerTotal + " vs " + dealerTotal + ")";
        } else if (dealerTotal > playerTotal) {
            lastResult = Result.DEALER_WIN;
            resultMessage = "😞 딜러 승리 (" + dealerTotal + " vs " + playerTotal + ")";
        } else {
            lastResult = Result.PUSH;
            player.pushBet();
            resultMessage = "🤝 무승부! 베팅금 반환";
        }
    }

    public GameState getState() { return state; }
    public Result getLastResult() { return lastResult; }
    public String getResultMessage() { return resultMessage; }
    public Player getPlayer() { return player; }
    public Dealer getDealer() { return dealer; }
    public boolean isGameOver() { return player.getBalance() <= 0; }
    public void setState(GameState state) { this.state = state; }
}
