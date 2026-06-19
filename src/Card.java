public class Card {
    public enum Suit { HEARTS, DIAMONDS, CLUBS, SPADES }
    public enum Rank {
        TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN,
        JACK, QUEEN, KING, ACE
    }

    private final Suit suit;
    private final Rank rank;

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public int getValue() {
        switch (rank) {
            case TWO: return 2; case THREE: return 3; case FOUR: return 4;
            case FIVE: return 5; case SIX: return 6; case SEVEN: return 7;
            case EIGHT: return 8; case NINE: return 9;
            case TEN: case JACK: case QUEEN: case KING: return 10;
            case ACE: return 11;
            default: return 0;
        }
    }

    public Suit getSuit() { return suit; }
    public Rank getRank() { return rank; }

    public String getSymbol() {
        switch (suit) {
            case HEARTS: return "♥";
            case DIAMONDS: return "♦";
            case CLUBS: return "♣";
            case SPADES: return "♠";
            default: return "?";
        }
    }

    public String getRankString() {
        switch (rank) {
            case TWO: return "2"; case THREE: return "3"; case FOUR: return "4";
            case FIVE: return "5"; case SIX: return "6"; case SEVEN: return "7";
            case EIGHT: return "8"; case NINE: return "9"; case TEN: return "10";
            case JACK: return "J"; case QUEEN: return "Q"; case KING: return "K";
            case ACE: return "A";
            default: return "?";
        }
    }

    @Override
    public String toString() {
        return getRankString() + getSymbol();
    }
}
