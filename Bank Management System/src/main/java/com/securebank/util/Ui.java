package com.securebank.util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

/** Central visual theme for every SecureBank Swing screen. */
public final class Ui {
    public static final Color NAVY = new Color(18, 45, 78);
    public static final Color BLUE = new Color(25, 105, 180);
    public static final Color BLUE_DARK = new Color(15, 73, 130);
    public static final Color GREEN = new Color(25, 145, 88);
    public static final Color GREEN_DARK = new Color(18, 110, 66);
    public static final Color RED = new Color(190, 55, 55);
    public static final Color PURPLE = new Color(110, 75, 160);
    public static final Color SLATE = new Color(82, 96, 112);

    public static final Color BACKGROUND = new Color(241, 245, 249);
    public static final Color SURFACE = Color.WHITE;
    public static final Color BORDER = new Color(205, 214, 225);
    public static final Color TEXT = new Color(25, 35, 48);
    public static final Color TEXT_SECONDARY = new Color(71, 85, 105);
    public static final Color TEXT_MUTED = new Color(100, 116, 139);

    private Ui() {}

    /** Call once after the application's Look & Feel has been selected. */
    public static void installTheme() {
        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Label.font", new Font("SansSerif", Font.PLAIN, 14));

        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("TextField.background", SURFACE);
        UIManager.put("TextField.caretForeground", TEXT);
        UIManager.put("PasswordField.foreground", TEXT);
        UIManager.put("PasswordField.background", SURFACE);
        UIManager.put("PasswordField.caretForeground", TEXT);

        UIManager.put("ComboBox.foreground", TEXT);
        UIManager.put("ComboBox.background", SURFACE);
        UIManager.put("ComboBox.selectionForeground", Color.WHITE);
        UIManager.put("ComboBox.selectionBackground", BLUE);

        UIManager.put("Table.foreground", TEXT);
        UIManager.put("Table.background", SURFACE);
        UIManager.put("Table.selectionForeground", Color.WHITE);
        UIManager.put("Table.selectionBackground", BLUE);
        UIManager.put("TableHeader.foreground", TEXT);
        UIManager.put("TableHeader.background", new Color(226, 232, 240));

        UIManager.put("ScrollPane.background", SURFACE);
        UIManager.put("Viewport.background", SURFACE);
        UIManager.put("OptionPane.background", SURFACE);
        UIManager.put("OptionPane.messageForeground", TEXT);
    }

    public static JPanel panel() {
        JPanel p = new JPanel(new BorderLayout(12, 12));
        p.setBorder(new EmptyBorder(18, 18, 18, 18));
        p.setBackground(BACKGROUND);
        return p;
    }

    public static JLabel title(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 26));
        l.setForeground(NAVY);
        return l;
    }

    public static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        l.setForeground(TEXT);
        return l;
    }

    public static JLabel secondary(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13));
        l.setForeground(TEXT_SECONDARY);
        return l;
    }

    public static JButton button(String text, Color color) {
        JButton b = new JButton(text);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setBackground(color);
        b.setOpaque(true);                 // Critical on macOS/Aqua
        b.setContentAreaFilled(true);      // Prevent white/blank button faces
        b.setBorderPainted(true);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 1),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static void styleTextField(JTextField field) {
        field.setForeground(TEXT);
        field.setBackground(SURFACE);
        field.setCaretColor(TEXT);
        field.setOpaque(true);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(7, 9, 7, 9)));
    }

    public static void stylePasswordField(JPasswordField field) {
        field.setForeground(TEXT);
        field.setBackground(SURFACE);
        field.setCaretColor(TEXT);
        field.setOpaque(true);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(7, 9, 7, 9)));
    }

    public static void styleComboBox(JComboBox<?> combo) {
        combo.setForeground(TEXT);
        combo.setBackground(SURFACE);
        combo.setOpaque(true);
    }

    public static void styleTable(JTable table) {
        table.setForeground(TEXT);
        table.setBackground(SURFACE);
        table.setSelectionForeground(Color.WHITE);
        table.setSelectionBackground(BLUE);
        table.setGridColor(BORDER);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setForeground(TEXT);
        table.getTableHeader().setBackground(new Color(226, 232, 240));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
    }

    public static String money(BigDecimal value) {
        return NumberFormat.getCurrencyInstance(new Locale("en", "IN"))
                .format(value == null ? BigDecimal.ZERO : value);
    }

    public static void info(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "SecureBank",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void error(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "SecureBank",
                JOptionPane.ERROR_MESSAGE);
    }
}
