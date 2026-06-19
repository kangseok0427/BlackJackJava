import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CardPanel extends JPanel {
    private List<Card> cards;
    private boolean hideSecond;
    private String title;

    public CardPanel(String title) {
        this.title = title;
        this.hideSecond = false;
        setOpaque(false);
        setPreferredSize(new Dimension(600, 160));
    }

    public void setCards(List<Card> cards, boolean hideSecond) {
        this.cards = cards;
        this.hideSecond = hideSecond;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 타이틀
        g2.setFont(new Font("맑은 고딕", Font.BOLD, 14));
        g2.setColor(new Color(220, 220, 220));
        g2.drawString(title, 10, 20);

        if (cards == null || cards.isEmpty()) return;

        int x = 10;
        int cardW = 70, cardH = 100;

        for (int i = 0; i < cards.size(); i++) {
            if (i == 1 && hideSecond) {
                // 뒷면
                g2.setColor(new Color(30, 80, 180));
                g2.fillRoundRect(x, 28, cardW, cardH, 10, 10);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial", Font.BOLD, 24));
                g2.drawString("?", x + 25, 90);
            } else {
                Card card = cards.get(i);
                boolean isRed = card.getSuit() == Card.Suit.HEARTS || card.getSuit() == Card.Suit.DIAMONDS;

                g2.setColor(Color.WHITE);
                g2.fillRoundRect(x, 28, cardW, cardH, 10, 10);
                g2.setColor(new Color(180, 180, 180));
                g2.drawRoundRect(x, 28, cardW, cardH, 10, 10);

                g2.setColor(isRed ? new Color(200, 30, 30) : new Color(20, 20, 20));
                g2.setFont(new Font("Arial", Font.BOLD, 16));
                g2.drawString(card.getRankString(), x + 5, 48);
                g2.setFont(new Font("Arial", Font.PLAIN, 20));
                g2.drawString(card.getSymbol(), x + 5, 68);

                // 가운데 큰 심볼
                g2.setFont(new Font("Arial", Font.PLAIN, 28));
                g2.drawString(card.getSymbol(), x + 18, 100);
            }
            x += cardW + 8;
        }
    }
}
