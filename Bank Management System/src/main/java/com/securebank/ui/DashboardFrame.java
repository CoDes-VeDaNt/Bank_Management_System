package com.securebank.ui;

import com.securebank.controller.AccountController;
import com.securebank.model.Session;
import com.securebank.util.Ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends FrameBase {
    private final Session session;
    private final AccountController controller = new AccountController();
    private final JLabel balanceLabel = new JLabel();

    public DashboardFrame(Session session) {
        super("SecureBank - Dashboard", 1050, 680);
        this.session = session;
        build();
        refresh();
    }

    private void build() {
        JPanel root = Ui.panel();

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Ui.BACKGROUND);
        header.add(Ui.title("SecureBank Dashboard"), BorderLayout.WEST);

        JPanel profile = new JPanel(new GridLayout(2, 1));
        profile.setBackground(Ui.BACKGROUND);
        JLabel name = new JLabel(session.getCustomer().getFullName());
        name.setFont(new Font("SansSerif", Font.BOLD, 14));
        profile.add(name);
        profile.add(new JLabel("Card: " + session.getMaskedCard()));
        header.add(profile, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setBackground(Ui.BACKGROUND);

        JPanel balance = new JPanel(new GridLayout(2, 1));
        balance.setBackground(Color.WHITE);
        balance.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        balance.add(new JLabel("AVAILABLE BALANCE"));
        balanceLabel.setFont(new Font("SansSerif", Font.BOLD, 30));
        balanceLabel.setForeground(Ui.GREEN);
        balance.add(balanceLabel);
        center.add(balance, BorderLayout.NORTH);

        JPanel actions = new JPanel(new GridLayout(2, 4, 12, 12));
        actions.setBackground(Ui.BACKGROUND);

        addAction(actions, "Deposit", Ui.GREEN, () -> new DepositFrame(this, session).setVisible(true));
        addAction(actions, "Cash Withdrawal", Ui.BLUE, () -> new WithdrawFrame(this, session).setVisible(true));
        addAction(actions, "Fast Cash", Ui.BLUE, () -> new FastCashFrame(this, session).setVisible(true));
        addAction(actions, "Balance Enquiry", Ui.NAVY, this::refresh);
        addAction(actions, "Mini Statement", Ui.NAVY, () -> new MiniStatementFrame(session).setVisible(true));
        addAction(actions, "Change PIN", new Color(110, 80, 160), () -> new PinChangeFrame(this, session).setVisible(true));
        addAction(actions, "Refresh", new Color(90, 100, 115), this::refresh);
        addAction(actions, "Logout", Ui.RED, () -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        center.add(actions, BorderLayout.CENTER);
        root.add(center, BorderLayout.CENTER);

        JLabel footer = new JLabel(
                "Account: " + session.getAccount().getAccountNumber() +
                "   |   Type: " + session.getAccount().getAccountType() +
                "   |   Status: " + session.getAccount().getStatus());
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private void addAction(JPanel panel, String text, Color color, final Runnable action) {
        JButton b = Ui.button(text, color);
        b.addActionListener(e -> action.run());
        panel.add(b);
    }

    public void refresh() {
        try {
            balanceLabel.setText(Ui.money(
                    controller.refresh(session.getAccount().getId()).getBalance()));
        } catch (Exception e) {
            Ui.error(this, "Could not refresh balance: " + e.getMessage());
        }
    }
}
