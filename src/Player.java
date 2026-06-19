public class Player {
    protected String name;
    protected Hand hand;
    protected int balance;
    protected int currentBet;

    public Player(String name, int initialBalance) {
        this.name = name;
        this.hand = new Hand();
        this.balance = initialBalance;
        this.currentBet = 0;
    }

    public void placeBet(int amount) {
        if (amount > balance) amount = balance;
        this.currentBet = amount;
        this.balance -= amount;
    }

    public void winBet() { balance += currentBet * 2; }
    public void winBlackjack() { balance += (int)(currentBet * 2.5); }
    public void pushBet() { balance += currentBet; }

    public void receiveCard(Card card) { hand.addCard(card); }
    public void clearHand() { hand.clear(); currentBet = 0; }

    public String getName() { return name; }
    public Hand getHand() { return hand; }
    public int getBalance() { return balance; }
    public int getCurrentBet() { return currentBet; }
}
