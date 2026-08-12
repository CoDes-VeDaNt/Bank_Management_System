package com.securebank.ui;

import com.securebank.controller.AuthController;
import com.securebank.model.Session;
import com.securebank.util.Ui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends FrameBase {
    private final JTextField cardField = new JTextField();
    private final JPasswordField pinField = new JPasswordField();
    private final AuthController controller = new AuthController();

    public LoginFrame() {
        super("SecureBank - ATM Login", 900, 600);
        build();
    }

    private void build() {
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(Ui.NAVY);

        JPanel box = new JPanel(new GridBagLayout());
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;

        JLabel logo = new JLabel("SECUREBANK");
        logo.setFont(new Font("SansSerif", Font.BOLD, 32));
        logo.setForeground(Ui.NAVY);
        box.add(logo, g);

        g.gridy++;
        JLabel subtitle = new JLabel("Bank Management & ATM System");
        subtitle.setForeground(Color.GRAY);
        box.add(subtitle, g);

        g.gridwidth = 1; g.gridy++;
        box.add(Ui.label("Card Number"), g);
        g.gridx = 1;
        Ui.styleTextField(cardField);
        box.add(cardField, g);

        g.gridx = 0; g.gridy++;
        box.add(Ui.label("4-digit PIN"), g);
        g.gridx = 1;
        Ui.stylePasswordField(pinField);
        box.add(pinField, g);

        g.gridx = 0; g.gridy++; g.gridwidth = 2;
        JButton login = Ui.button("SIGN IN", Ui.BLUE);
        box.add(login, g);

        g.gridy++;
        JButton signup = Ui.button("OPEN NEW ACCOUNT", Ui.GREEN);
        box.add(signup, g);

        g.gridy++;
        JLabel note = new JLabel("Local demo application - no real banking credentials");
        note.setFont(new Font("SansSerif", Font.PLAIN, 11));
        note.setForeground(Color.GRAY);
        box.add(note, g);

        login.addActionListener(e -> login());
        signup.addActionListener(e -> {
            dispose();
            new SignupFrame().setVisible(true);
        });

        root.add(box);
        setContentPane(root);
    }

    private void login() {
        try {
            String card = cardField.getText().replaceAll("\\s+", "");
            String pin = new String(pinField.getPassword());

            Session session = controller.login(card, pin);

            if (session == null) {
                Ui.error(this, "Invalid card number/PIN or inactive account.");
                return;
            }

            dispose();
            new DashboardFrame(session).setVisible(true);
        } catch (Exception e) {
            Ui.error(this, "Login failed: " + e.getMessage());
        }
    }
}
