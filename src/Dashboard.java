import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;

public class Dashboard extends JPanel {

    public Gui mainPage;
    public CardLayout rightCardLayout;
    public JPanel rightSide;

    public JButton btnBrowse, btnRecommend, btnLogout, btnQuit;
    public JLabel lblWelcome;

    public JPanel bookShelfContainer;
    public JScrollPane scrollPane;
    public JButton btnLArrow, btnRArrow;

    public JLabel lblSelected;
    public JComboBox<Integer> ratingBox;
    public JButton btnSubmitRat;
    public int selectedIdx = -1;

    public Dashboard(Gui main) {
        this.mainPage = main;
        this.setLayout(new BorderLayout());

        //LEFT SIDE MENU BAR
        JPanel sidePanel = new JPanel(new GridBagLayout());
        sidePanel.setBackground(new Color(0, 63, 108));
        sidePanel.setPreferredSize(new Dimension(220, 650));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        lblWelcome = new JLabel("Welcome user", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblWelcome.setForeground(Color.WHITE);
        gbc.gridy = 0;
        sidePanel.add(lblWelcome, gbc);

        btnBrowse = new JButton("Browse Books");
        gbc.gridy = 1;
        sidePanel.add(btnBrowse, gbc);

        btnRecommend = new JButton("For You");
        gbc.gridy = 2;
        sidePanel.add(btnRecommend, gbc);

        btnLogout = new JButton("Log Out");
        btnLogout.setBackground(new Color(191, 20, 20));
        btnLogout.setForeground(Color.WHITE);
        gbc.gridy = 3;
        sidePanel.add(btnLogout, gbc);

        btnQuit = new JButton("Quit");
        btnQuit.setBackground(new Color(191, 20, 20));
        btnQuit.setForeground(Color.WHITE);
        gbc.gridy = 4; gbc.weighty = 1.0; gbc.anchor = GridBagConstraints.SOUTH;
        sidePanel.add(btnQuit, gbc);

        this.add(sidePanel, BorderLayout.WEST);

        //MAIN AREA FOR BOOKS
        rightCardLayout = new CardLayout();
        rightSide = new JPanel(rightCardLayout);

        rightSide.add(createBrowse(), "BROWSE_VIEW");
        rightSide.add(createRecom(), "RECOMMEND_VIEW");

        this.add(rightSide, BorderLayout.CENTER);

        btnBrowse.addActionListener(e ->
                rightCardLayout.show(rightSide, "BROWSE_VIEW")
        );
        btnRecommend.addActionListener(e ->
                rightCardLayout.show(rightSide, "RECOMMEND_VIEW")
        );
        btnLogout.addActionListener(e -> {
            mainPage.loggedInUserIndex = -1;
            mainPage.changeScreen("LOGIN_SCREEN");
        });
        btnQuit.addActionListener(e -> System.exit(0));
    }

    public void updateName(String name) {
        lblWelcome.setText("Welcome, " + name + "!");
    }

    public void refreshBooksDisplay() {
        bookShelfContainer.removeAll();
        ArrayList<Book> books = mainPage.masterBookList;

        for (int i = 0; i < books.size(); i++) {
            Book currentBook = books.get(i);
            JPanel bookCard = createBookCard(
                    currentBook.getTitle(),
                    String.format("%.1f", currentBook.getAverageRating()),
                    i
            );
            bookShelfContainer.add(bookCard);
        }
        bookShelfContainer.revalidate();
        bookShelfContainer.repaint();
    }

    public JPanel createBrowse() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0, 63, 108));

        JPanel shelfPanel = new JPanel(new BorderLayout());
        shelfPanel.setBackground(new Color(0, 63, 108));
        shelfPanel.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.GRAY), null, 0, 0, null, Color.WHITE));

        btnLArrow = new JButton("<");
        btnRArrow = new JButton(">");

        bookShelfContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        bookShelfContainer.setBackground(new Color(147, 164, 255));

        scrollPane = new JScrollPane(bookShelfContainer);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null);

        shelfPanel.add(btnLArrow, BorderLayout.WEST);
        shelfPanel.add(scrollPane, BorderLayout.CENTER);
        shelfPanel.add(btnRArrow, BorderLayout.EAST);

        panel.add(shelfPanel, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new GridBagLayout());
        actionPanel.setBackground(new Color(5, 19, 92));
        actionPanel.setPreferredSize(new Dimension(680, 180));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        lblSelected = new JLabel("Click on any book above to select and rate it.", SwingConstants.CENTER);
        lblSelected.setFont(new Font("SansSerif", Font.ITALIC, 15));
        lblSelected.setForeground(Color.LIGHT_GRAY);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        actionPanel.add(lblSelected, gbc);

        Integer[] ratingsRange = {-5, -4, -3, -2, -1, 0, 1, 2, 3, 4, 5};
        ratingBox = new JComboBox<>(ratingsRange);
        ratingBox.setSelectedItem(0);
        ratingBox.setEnabled(false);
        gbc.gridy = 1; gbc.gridwidth = 1; gbc.gridx = 0;
        actionPanel.add(ratingBox, gbc);

        btnSubmitRat = new JButton("Submit Rating");
        btnSubmitRat.setEnabled(false);
        gbc.gridx = 1;
        actionPanel.add(btnSubmitRat, gbc);

        panel.add(actionPanel, BorderLayout.SOUTH);

        btnRArrow.addActionListener(e -> {
            JScrollBar bar = scrollPane.getHorizontalScrollBar();
            bar.setValue(bar.getValue() + 160);
        });
        btnLArrow.addActionListener(e -> {
            JScrollBar bar = scrollPane.getHorizontalScrollBar();
            bar.setValue(bar.getValue() - 160);
        });

        btnSubmitRat.addActionListener(e -> {
            int ratingChosen = (Integer) ratingBox.getSelectedItem();
            JOptionPane.showMessageDialog(this, "Logged selection for entry index " + selectedIdx);
        });

        return panel;
    }

    private JPanel createBookCard(String title, String averageRating, final int bookIndex) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(0, 9, 60));
        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        card.setPreferredSize(new Dimension(140, 210));

        JLabel lblImg = new JLabel("BOOK IMAGE", SwingConstants.CENTER);
        lblImg.setPreferredSize(new Dimension(120, 130));
        lblImg.setMaximumSize(new Dimension(120, 130));
        lblImg.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        lblImg.setForeground(new Color(255, 240, 240));
        lblImg.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(lblImg);

        card.add(Box.createVerticalStrut(5));

        String shortTitle = title.length() > 15 ? title.substring(0, 12) + "..." : title;
        JLabel titleLabel = new JLabel(shortTitle, SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setToolTipText(title);
        card.add(titleLabel);

        JLabel lblRating = new JLabel("⭐ Avg: " + averageRating, SwingConstants.CENTER);
        lblRating.setForeground(new Color(250, 204, 21));
        lblRating.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lblRating.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(lblRating);

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectedIdx = bookIndex;
                lblSelected.setText("Selected Book: " + title);
                lblSelected.setFont(new Font("SansSerif", Font.BOLD, 15));
                lblSelected.setForeground(Color.WHITE);
                ratingBox.setEnabled(true);
                btnSubmitRat.setEnabled(true);
            }
        });

        return card;
    }

    private JPanel createRecom() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(39, 39, 42));
        panel.add(new JLabel("<html><h1 style='color:white; margin-top:20px;'>Top 5 Recommendations (Milestone C)</h1></html>"));
        return panel;
    }
}