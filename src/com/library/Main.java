package com.library;

import com.library.ui.MainFrame;
import javax.swing.SwingUtilities;

public class Main {
    static void main() {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}