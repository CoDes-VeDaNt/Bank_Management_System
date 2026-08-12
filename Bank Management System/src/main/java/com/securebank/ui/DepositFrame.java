package com.securebank.ui;

import com.securebank.controller.AccountController;
import com.securebank.model.Session;
import com.securebank.util.Ui;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class DepositFrame extends FrameBase {
    private final DashboardFrame owner;
    private final Session session;
    private final JTextField amount = new JTextField();
    private final AccountController controller = new AccountController();

    public DepositFrame(DashboardFrame owner, Session session) {
        super("SecureBank - Deposit", 520, 320);
        this.owner = owner;
        this.session = session;
        build();
    }

    private void build() {
        JPanel p = Ui.panel();
        p.add(Ui.title("Cash Deposit"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.setBackground(Ui.BACKGROUND);
        form.add(Ui.label("Amount (₹)"));
        Ui.styleTextField(amount);
        form.add(amount);
        form.add(Ui.label("Security"));
        form.add(Ui.secondary("Validated + transaction logged"));
        p.add(form, BorderLayout.CENTER);

        JButton submit = Ui.button("DEPOSIT", Ui.GREEN);
        submit.addActionListener(e -> submit());
        p.add(submit, BorderLayout.SOUTH);
        setContentPane(p);
    }

    private void submit() {
        try {
            String ref = controller.deposit(session.getAccount().getId(),
                    new BigDecimal(amount.getText().trim()));
            Ui.info(this, "Deposit successful.\nReference: " + ref);
            owner.refresh();
            dispose();
        } catch (Exception e) {
            Ui.error(this, e.getMessage());
        }
    }
}
