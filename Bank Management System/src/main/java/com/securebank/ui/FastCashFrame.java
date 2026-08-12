package com.securebank.ui;

import com.securebank.controller.AccountController;
import com.securebank.model.Session;
import com.securebank.util.Ui;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class FastCashFrame extends FrameBase {
    private final DashboardFrame owner;
    private final Session session;
    private final AccountController controller = new AccountController();

    public FastCashFrame(DashboardFrame owner, Session session) {
        super("SecureBank - Fast Cash", 620, 420);
        this.owner = owner;
        this.session = session;
        build();
    }

    private void build() {
        JPanel root = Ui.panel();
        root.add(Ui.title("Fast Cash"), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 2, 12, 12));
        grid.setBackground(Ui.BACKGROUND);

        int[] values = {100, 500, 1000, 2000, 5000, 10000};
        for (final int value : values) {
            JButton b = Ui.button("₹" + value, Ui.BLUE);
            b.addActionListener(e -> withdraw(value));
            grid.add(b);
        }

        root.add(grid, BorderLayout.CENTER);
        setContentPane(root);
    }

    private void withdraw(int value) {
        try {
            String ref = controller.withdraw(session.getAccount().getId(),
                    BigDecimal.valueOf(value), "FAST CASH");
            Ui.info(this, "₹" + value + " withdrawn.\nReference: " + ref);
            owner.refresh();
            dispose();
        } catch (Exception e) {
            Ui.error(this, e.getMessage());
        }
    }
}
