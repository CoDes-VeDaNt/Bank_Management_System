package com.securebank;

import com.securebank.service.DatabaseInitializer;
import com.securebank.ui.LoginFrame;
import com.securebank.util.Ui;

import javax.swing.*;
import java.awt.*;

public final class App {
    private App() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    DatabaseInitializer.initialize();

                    try {
                        UIManager.setLookAndFeel(
                                UIManager.getSystemLookAndFeelClassName());
                    } catch (Exception ignored) {
                        // Java's default Swing look and feel is acceptable.
                    }

                    Ui.installTheme();

                    LoginFrame frame = new LoginFrame();
                    frame.setIconImage(createIcon());
                    frame.setVisible(true);

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                            null,
                            "SecureBank could not start.\n\n" + e.getMessage(),
                            "Startup Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private static Image createIcon() {
        return new java.awt.image.BufferedImage(
                1, 1, java.awt.image.BufferedImage.TYPE_INT_ARGB);
    }
}
