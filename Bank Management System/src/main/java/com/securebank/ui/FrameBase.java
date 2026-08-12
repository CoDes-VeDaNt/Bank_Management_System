package com.securebank.ui;

import com.securebank.util.Ui;

import javax.swing.*;
import java.awt.*;

public abstract class FrameBase extends JFrame {
    protected FrameBase(String title, int width, int height) {
        super(title);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(width, height);
        setMinimumSize(new Dimension(760, 520));
        getContentPane().setBackground(Ui.BACKGROUND);
        setLocationRelativeTo(null);
    }
}
