package main;

import javax.swing.SwingUtilities;
import ui.MilitaryDashboardGUI;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MilitaryDashboardGUI();
        });
    }
}
