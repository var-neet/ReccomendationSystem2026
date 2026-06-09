import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Gui extends JFrame {

    public CardLayout cardLayout;
    public JPanel mainPanel;

    public ArrayList<Book> masterBookList = new ArrayList<>();
    public ArrayList<String> customerNames = new ArrayList<>();
    public ArrayList<ArrayList<Integer>> ratingsGrid = new ArrayList<>();
    public int loggedInUserIndex = -1; //

    LoginGui loginPanel;
    Dashboard dashPanel;

    public Gui() {

        this.setTitle("Indigo Book Engine");
        this.setSize(950, 680);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        loadBooksFromFile("C:\\Users\\satpa\\IdeaProjects\\RecommendationSystems\\books55 (1) (1) (1).txt");

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        loginPanel = new LoginGui(this);
        dashPanel = new Dashboard(this);

        mainPanel.add(loginPanel, "LOGIN_SCREEN");
        mainPanel.add(dashPanel, "DASHBOARD_SCREEN");

        this.add(mainPanel);
        cardLayout.show(mainPanel, "LOGIN_SCREEN");
        dashPanel.refreshBooksDisplay();
        this.setVisible(true);
    }

    private void loadBooksFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length >= 2) {
                    masterBookList.add(new Book(data[0].trim(), data[1].trim()));
                }
            }
            System.out.println(masterBookList.size() + " books loaded");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "could not find books.txt file!!!");
        }
    }

    public void changeScreen(String screenName) {
        if (screenName.equals("DASHBOARD_SCREEN") && loggedInUserIndex != -1) {
            dashPanel.updateName(customerNames.get(loggedInUserIndex));
            dashPanel.refreshBooksDisplay();
        }
        cardLayout.show(mainPanel, screenName);
    }

}