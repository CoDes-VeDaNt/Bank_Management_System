package com.securebank.ui;

import com.securebank.controller.AccountController;
import com.securebank.model.Session;
import com.securebank.util.Ui;

import javax.swing.*;
import java.awt.*;

public class PinChangeFrame extends FrameBase {
    private final DashboardFrame owner;
    private final Session session;
    private final JPasswordField current = new JPasswordField();
    private final JPasswordField next = new JPasswordField();
    private final JPasswordField confirm = new JPasswordField();
    private final AccountController controller = new AccountController();

    public PinChangeFrame(DashboardFrame owner, Session session) {
        super("SecureBank - Change PIN", 520, 350);
        this.owner = owner;
        this.session = session;
        build();
    }

    private void build() {
        JPanel p = Ui.panel();
        p.add(Ui.title("Change PIN"), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.setBackground(Ui.BACKGROUND);
        form.add(Ui.label("Current PIN")); Ui.stylePasswordField(current); form.add(current);
        form.add(Ui.label("New PIN")); Ui.stylePasswordField(next); form.add(next);
        form.add(Ui.label("Confirm PIN")); Ui.stylePasswordField(confirm); form.add(confirm);
        p.add(form, BorderLayout.CENTER);

        JButton submit = Ui.button("CHANGE PIN", new Color(110, 80, 160));
        submit.addActionListener(e -> submit());
        p.add(submit, BorderLayout.SOUTH);
        setContentPane(p);
    }

    private void submit() {
        String a = new String(current.getPassword());
        String b = new String(next.getPassword());
        String c = new String(confirm.getPassword());

        if (!b.equals(c)) {
            Ui.error(this, "New PIN and confirmation do not match.");
            return;
        }

        try {
            controller.changePin(session.getAccount().getId(), a, b);
            Ui.info(this, "PIN changed successfully.");
            owner.refresh();
            dispose();
        } catch (Exception e) {
            Ui.error(this, e.getMessage());
        }
    }
}
