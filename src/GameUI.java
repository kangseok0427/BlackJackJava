import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class GameUI extends JFrame {
    private BlackjackGame game;
    private CardPanel dealerPanel, playerPanel;
    private JLabel dealerScoreLabel, playerScoreLabel;
    private JLabel balanceLabel, betLabel, messageLabel, dealerActionLabel;
    private JButton hitBtn, standBtn, doubleBtn, dealBtn;
    private JSlider betSlider;
    private JLabel betSliderLabel;

    public GameUI() {
        game = new BlackjackGame("플레이어");
        setupUI();
    }

    private void setupUI() {
        setTitle("♠ Blackjack");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        // 메인 패널
        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(new Color(20, 80, 40));
        main.setBorder(new EmptyBorder(15, 15, 15, 15));

        // 상단 - 딜러
        JPanel dealerArea = new JPanel(new BorderLayout(5, 5));
        dealerArea.setOpaque(false);
        dealerScoreLabel = new JLabel("딜러: ?");
        dealerScoreLabel.setForeground(new Color(220, 220, 220));
        dealerScoreLabel.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        dealerPanel = new CardPanel("딜러");
        dealerActionLabel = new JLabel(" ");
        dealerActionLabel.setForeground(new Color(255, 220, 80));
        dealerActionLabel.setFont(new Font("맑은 고딕", Font.BOLD, 13));
        dealerArea.add(dealerScoreLabel, BorderLayout.NORTH);
        dealerArea.add(dealerPanel, BorderLayout.CENTER);
        dealerArea.add(dealerActionLabel, BorderLayout.SOUTH);

        // 중앙 - 메시지
        messageLabel = new JLabel("베팅하고 Deal을 누르세요!", JLabel.CENTER);
        messageLabel.setForeground(Color.WHITE);
        messageLabel.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        messageLabel.setPreferredSize(new Dimension(700, 40));

        // 하단 - 플레이어
        JPanel playerArea = new JPanel(new BorderLayout(5, 5));
        playerArea.setOpaque(false);
        playerScoreLabel = new JLabel("플레이어: 0");
        playerScoreLabel.setForeground(new Color(220, 220, 220));
        playerScoreLabel.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        playerPanel = new CardPanel("플레이어");
        playerArea.add(playerScoreLabel, BorderLayout.NORTH);
        playerArea.add(playerPanel, BorderLayout.CENTER);

        // 컨트롤 패널
        JPanel controlPanel = new JPanel(new BorderLayout(10, 8));
        controlPanel.setOpaque(false);

        // 정보 패널
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 5));
        infoPanel.setOpaque(false);
        balanceLabel = new JLabel("잔액: $1000");
        balanceLabel.setForeground(new Color(100, 255, 100));
        balanceLabel.setFont(new Font("맑은 고딕", Font.BOLD, 15));
        betLabel = new JLabel("베팅: $0");
        betLabel.setForeground(new Color(255, 220, 80));
        betLabel.setFont(new Font("맑은 고딕", Font.BOLD, 15));
        infoPanel.add(balanceLabel);
        infoPanel.add(betLabel);

        // 슬라이더
        JPanel sliderPanel = new JPanel(new BorderLayout(5, 0));
        sliderPanel.setOpaque(false);
        betSlider = new JSlider(10, 500, 50);
        betSlider.setOpaque(false);
        betSlider.setForeground(Color.WHITE);
        betSliderLabel = new JLabel("베팅금액: $50", JLabel.CENTER);
        betSliderLabel.setForeground(Color.WHITE);
        betSliderLabel.setFont(new Font("맑은 고딕", Font.PLAIN, 13));
        betSlider.addChangeListener(e -> betSliderLabel.setText("베팅금액: $" + betSlider.getValue()));
        sliderPanel.add(betSliderLabel, BorderLayout.NORTH);
        sliderPanel.add(betSlider, BorderLayout.CENTER);

        // 버튼 패널
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnPanel.setOpaque(false);
        hitBtn = createBtn("히트", new Color(60, 140, 60));
        standBtn = createBtn("스탠드", new Color(160, 60, 60));
        doubleBtn = createBtn("더블다운", new Color(60, 80, 160));
        dealBtn = createBtn("Deal ▶", new Color(180, 140, 20));

        hitBtn.addActionListener(e -> onHit());
        standBtn.addActionListener(e -> onStand());
        doubleBtn.addActionListener(e -> onDouble());
        dealBtn.addActionListener(e -> onDeal());

        btnPanel.add(hitBtn);
        btnPanel.add(standBtn);
        btnPanel.add(doubleBtn);
        btnPanel.add(dealBtn);

        controlPanel.add(infoPanel, BorderLayout.NORTH);
        controlPanel.add(sliderPanel, BorderLayout.CENTER);
        controlPanel.add(btnPanel, BorderLayout.SOUTH);

        main.add(dealerArea, BorderLayout.NORTH);
        main.add(messageLabel, BorderLayout.CENTER);
        main.add(playerArea, BorderLayout.EAST);

        JPanel bottomArea = new JPanel(new BorderLayout());
        bottomArea.setOpaque(false);
        bottomArea.add(playerArea, BorderLayout.NORTH);
        bottomArea.add(controlPanel, BorderLayout.SOUTH);

        main.add(bottomArea, BorderLayout.SOUTH);

        add(main);
        updateButtons();
        setVisible(true);
    }

    private JButton createBtn(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("맑은 고딕", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(100, 38));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void onDeal() {
        int bet = betSlider.getValue();
        if (bet > game.getPlayer().getBalance()) {
            messageLabel.setText("잔액이 부족합니다!");
            return;
        }
        game.startRound(bet);
        updateUI(true);
        if (game.getState() == BlackjackGame.GameState.ROUND_OVER) {
            showResult();
        }
    }

    private void onHit() {
        boolean canContinue = game.playerHit();
        updateUI(true);
        if (!canContinue) showResult();
    }

    private void onStand() {
        game.playerStand();
        updateUI(false);
        showResult();
    }

    private void onDouble() {
        game.playerDoubleDown();
        updateUI(false);
        showResult();
    }

    private void showResult() {
        messageLabel.setText(game.getResultMessage());
        dealerActionLabel.setText(game.getDealer().getLastAction());
        updateUI(false);
        updateButtons();
        balanceLabel.setText("잔액: $" + game.getPlayer().getBalance());

        if (game.isGameOver()) {
            int opt = JOptionPane.showConfirmDialog(this,
                "잔액이 없습니다. 다시 시작할까요?", "게임 오버",
                JOptionPane.YES_NO_OPTION);
            if (opt == JOptionPane.YES_OPTION) {
                game = new BlackjackGame("플레이어");
                messageLabel.setText("새 게임 시작! 베팅하고 Deal을 누르세요.");
                dealerPanel.setCards(null, false);
                playerPanel.setCards(null, false);
                dealerScoreLabel.setText("딜러: ?");
                playerScoreLabel.setText("플레이어: 0");
                balanceLabel.setText("잔액: $1000");
                dealerActionLabel.setText(" ");
            } else dispose();
        } else {
            game.setState(BlackjackGame.GameState.BETTING);
            updateButtons();
        }
    }

    private void updateUI(boolean hideDealerSecond) {
        var dealerCards = game.getDealer().getHand().getCards();
        var playerCards = game.getPlayer().getHand().getCards();

        dealerPanel.setCards(dealerCards, hideDealerSecond);
        playerPanel.setCards(playerCards, false);

        if (hideDealerSecond && !dealerCards.isEmpty()) {
            dealerScoreLabel.setText("딜러: " + dealerCards.get(0).getValue() + " + ?");
        } else {
            dealerScoreLabel.setText("딜러: " + game.getDealer().getHand().getTotal());
        }
        playerScoreLabel.setText("플레이어: " + game.getPlayer().getHand().getTotal());
        betLabel.setText("베팅: $" + game.getPlayer().getCurrentBet());
        balanceLabel.setText("잔액: $" + game.getPlayer().getBalance());
        updateButtons();
    }

    private void updateButtons() {
        boolean isBetting = game.getState() == BlackjackGame.GameState.BETTING;
        boolean isPlayerTurn = game.getState() == BlackjackGame.GameState.PLAYER_TURN;
        dealBtn.setEnabled(isBetting);
        betSlider.setEnabled(isBetting);
        hitBtn.setEnabled(isPlayerTurn);
        standBtn.setEnabled(isPlayerTurn);
        doubleBtn.setEnabled(isPlayerTurn && game.getPlayer().getHand().size() == 2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameUI::new);
    }
}
