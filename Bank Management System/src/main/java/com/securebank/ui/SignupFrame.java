package com.securebank.ui;

import com.securebank.controller.SignupController;
import com.securebank.service.OnboardingService;
import com.securebank.util.Ui;

import javax.swing.*;
import java.awt.*;

public class SignupFrame extends FrameBase {
    private final CardLayout cards = new CardLayout();
    private final JPanel pages = new JPanel(cards);
    private final SignupController controller = new SignupController();

    private final JTextField name = new JTextField();
    private final JTextField father = new JTextField();
    private final JTextField dob = new JTextField("2000-01-01");
    private final JComboBox<String> gender =
            new JComboBox<String>(new String[]{"Male", "Female", "Other"});
    private final JTextField email = new JTextField();
    private final JComboBox<String> marital =
            new JComboBox<String>(new String[]{"Unmarried", "Married", "Other"});
    private final JTextField address = new JTextField();
    private final JTextField city = new JTextField();
    private final JTextField state = new JTextField();
    private final JTextField pincode = new JTextField();

    private final JTextField pan = new JTextField();
    private final JTextField aadhaar = new JTextField();

    private final JComboBox<String> accountType =
            new JComboBox<String>(new String[]{
                    "Saving Account", "Current Account",
                    "Fixed Deposit Account", "Recurring Deposit Account"});

    public SignupFrame() {
        super("SecureBank - New Account", 950, 680);
        build();
    }

    private void build() {
        JPanel root = Ui.panel();
        root.add(Ui.title("New Customer Onboarding"), BorderLayout.NORTH);

        pages.add(personalPage(), "1");
        pages.add(identityPage(), "2");
        pages.add(accountPage(), "3");
        root.add(pages, BorderLayout.CENTER);

        JPanel navigation = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        navigation.setBackground(Ui.BACKGROUND);

        JButton cancel = Ui.button("CANCEL", Ui.RED);
        JButton next = Ui.button("NEXT", Ui.BLUE);
        JButton create = Ui.button("CREATE ACCOUNT", Ui.GREEN);

        navigation.add(cancel);
        navigation.add(next);
        navigation.add(create);
        root.add(navigation, BorderLayout.SOUTH);

        cancel.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        next.addActionListener(e -> {
            if (validateCurrent()) cards.next(pages);
        });

        create.addActionListener(e -> createAccount());

        setContentPane(root);
        cards.show(pages, "1");
    }

    private JPanel personalPage() {
        JPanel p = form();
        row(p, "Full name", name);
        row(p, "Father's name", father);
        row(p, "DOB (YYYY-MM-DD)", dob);
        row(p, "Gender", gender);
        row(p, "Email", email);
        row(p, "Marital status", marital);
        row(p, "Address", address);
        row(p, "City", city);
        row(p, "State", state);
        row(p, "Pincode", pincode);
        styleFormInputs();
        return p;
    }

    private JPanel identityPage() {
        JPanel p = form();
        row(p, "PAN", pan);
        row(p, "Aadhaar", aadhaar);
        JLabel note = Ui.secondary(
                "<html>Demo validation only. Do not enter real sensitive identity data.</html>");
        row(p, "Important", note);
        styleFormInputs();
        return p;
    }

    private JPanel accountPage() {
        JPanel p = form();
        row(p, "Account type", accountType);

        JLabel services = new JLabel(
                "<html>Included services:<br>" +
                "• ATM Card<br>" +
                "• Balance Enquiry<br>" +
                "• Deposit / Withdrawal<br>" +
                "• Mini Statement<br>" +
                "• PIN Change</html>");
        row(p, "Services", services);

        JLabel security = new JLabel(
                "<html>A random card number and 4-digit temporary PIN are generated. " +
                "The PIN is stored as a PBKDF2 hash.</html>");
        row(p, "Security", security);
        styleFormInputs();

        return p;
    }

    private JPanel form() {
        JPanel p = new JPanel(new GridLayout(0, 2, 12, 12));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        return p;
    }

    private void row(JPanel p, String label, Component field) {
        JLabel l = Ui.label(label);
        p.add(l);
        p.add(field);
    }

    private void styleFormInputs() {
        Ui.styleTextField(name); Ui.styleTextField(father); Ui.styleTextField(dob);
        Ui.styleTextField(email); Ui.styleTextField(address); Ui.styleTextField(city);
        Ui.styleTextField(state); Ui.styleTextField(pincode); Ui.styleTextField(pan);
        Ui.styleTextField(aadhaar);
        Ui.styleComboBox(gender); Ui.styleComboBox(marital); Ui.styleComboBox(accountType);
    }

    private boolean validateCurrent() {
        if (name.getText().trim().isEmpty()) {
            Ui.error(this, "Full name is required.");
            return false;
        }
        return true;
    }

    private void createAccount() {
        try {
            if (!validateAll()) return;

            OnboardingService.Result r = controller.create(
                    name.getText().trim(),
                    father.getText().trim(),
                    dob.getText().trim(),
                    (String) gender.getSelectedItem(),
                    email.getText().trim(),
                    (String) marital.getSelectedItem(),
                    address.getText().trim(),
                    city.getText().trim(),
                    state.getText().trim(),
                    pincode.getText().trim(),
                    pan.getText().trim(),
                    aadhaar.getText().trim(),
                    (String) accountType.getSelectedItem());

            JOptionPane.showMessageDialog(this,
                    "ACCOUNT CREATED SUCCESSFULLY\n\n" +
                    "Application: " + r.getApplicationNo() + "\n" +
                    "Account Number: " + r.getAccountNumber() + "\n" +
                    "Card Number: " + r.getCardNumber() + "\n" +
                    "Temporary PIN: " + r.getPin() +
                    "\n\nSave these test credentials.",
                    "SecureBank", JOptionPane.INFORMATION_MESSAGE);

            dispose();
            new LoginFrame().setVisible(true);

        } catch (Exception e) {
            Ui.error(this, "Account creation failed: " + e.getMessage());
        }
    }

    private boolean validateAll() {
        if (!validateCurrent()) return false;
        if (!pincode.getText().matches("\\d{6}")) {
            Ui.error(this, "Pincode must contain 6 digits.");
            return false;
        }
        if (!pan.getText().matches("[A-Za-z]{5}\\d{4}[A-Za-z]")) {
            Ui.error(this, "PAN must look like ABCDE1234F.");
            return false;
        }
        if (!aadhaar.getText().matches("\\d{12}")) {
            Ui.error(this, "Aadhaar must contain 12 digits.");
            return false;
        }
        return true;
    }
}
