import javax.swing.*;
import java.awt.*;

public class LoginGui extends JPanel {

    private Gui mainController;

    // UPGRADE: Use JComponents instead of old AWT components
    private JLabel enterUser, enterPass;
    private JTextField username;
    private JPasswordField pass;
    private JButton create, sign;

    public LoginGui(Gui controller) {
        this.mainController = controller;

        this.setLayout(new GridBagLayout());
        this.setBackground(new Color(0, 63, 108));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        enterUser = new JLabel("Enter your username:");
        enterUser.setFont(new Font("SansSerif", Font.BOLD, 16));
        enterUser.setForeground(Color.WHITE);

        username = new JTextField(15);

        enterPass = new JLabel("Enter your password:");
        enterPass.setFont(new Font("SansSerif", Font.BOLD, 16));
        enterPass.setForeground(Color.WHITE);

        pass = new JPasswordField(15);

        sign = new JButton("Sign In");
        create = new JButton("Create Account");

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        this.add(enterUser, gbc);

        gbc.gridy = 1;
        this.add(username, gbc);

        gbc.gridy = 2;
        this.add(enterPass, gbc);

        gbc.gridy = 3;
        this.add(pass, gbc);

        // Put buttons side-by-side on row 4
        gbc.gridwidth = 1;
        gbc.gridy = 4; gbc.gridx = 0;
        this.add(sign, gbc);

        gbc.gridx = 1;
        this.add(create, gbc);

        sign.addActionListener(e -> mainController.changeScreen("DASHBOARD_SCREEN"));
    }
}