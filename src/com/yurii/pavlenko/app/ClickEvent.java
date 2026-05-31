package com.yurii.pavlenko.app;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Custom frame architecture isolating low-level mouse gesture tracking and real-time state counter mutations.
 */
public class ClickEvent extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ClickEvent app = new ClickEvent();
            app.setVisible(true);
        });
    }

    /**
     * Constructs the window workspace layout and hooks spatial mouse interaction pipelines.
     */
    public ClickEvent() {
        super("Mouse Click Event Demo");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        // Core presentation panel container targeting spatial mouse click bindings
        JPanel targetPanel = new JPanel(new BorderLayout());
        targetPanel.setBackground(Color.LIGHT_GRAY);
        add(targetPanel);

        // Explicit visual dashboard label to display click progression totals
        JLabel counterLabel = new JLabel("Clicks: 0", JLabel.CENTER);
        counterLabel.setFont(new Font("Arial", Font.BOLD, 24));
        targetPanel.add(counterLabel, BorderLayout.CENTER);

        // Attach a streamlined spatial adapter tracking system user gestures
        targetPanel.addMouseListener(new MouseAdapter() {
            private int clickCount = 0; // Encapsulated internal mutable state field

            @Override
            public void mouseClicked(MouseEvent e) {
                // Execute standard increment and refresh the synchronized text metrics layout
                clickCount++;
                counterLabel.setText("Clicks: " + clickCount);
            }
        });
    }
}
