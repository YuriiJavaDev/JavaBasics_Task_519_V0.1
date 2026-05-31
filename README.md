# Component Event Interaction: Mouse Click Event Tracking (JavaBasics_Task_519_V0.1)

## 📖 Description
In advanced graphical user interfaces, capturing precision mouse interactions directly on structural container coordinates—rather than relying solely on abstract button components—is essential for spatial coordinate tracking and customized interactive canvases. This project introduces low-level mouse event delegation using Java Swing's **`MouseAdapter`** core class. By overlaying a spatial listener onto a standard **`JPanel`**, the system intercepts physical user mouse click dispatches across any coordinate area of the panel substrate. Each detected click event triggers an encapsulated state mutator that increments a primitive counter and synchronizes the updated value seamlessly within a presentation **`JLabel`** layout.

## 📋 Requirements Compliance
- **Spatial Interaction Capturing**: Mounted a dedicated mouse click processing stream directly onto a raw `JPanel`.
- **Boilerplate Reduction via Adapters**: Leveraged `MouseAdapter` to selectively override only the `mouseClicked` routine.
- **State Serialization Lifecycle**: Kept the primitive tracking variable isolated inside the frame initialization context.
- **Dynamic View Layout Synchronization**: Formatted and refreshed the visual label text layout instantly via `setText()`.

## 🚀 Architectural Stack
- Java 17+ (Java AWT Event Delegation Model, Java Swing)

## 🏗️ Implementation Details
- **ClickEvent**: The principal setup window framing the layout tracking matrix and coordinating mouse input dispatches.

## 📋 Expected result
*(Every left, right, or wheel click inside the gray panel area increments the visual counter metric instantly)*
```text
Clicks: 1
Clicks: 2
Clicks: 3
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_519/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── ClickEvent.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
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

public class ClickEvent extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ClickEvent app = new ClickEvent();
            app.setVisible(true);
        });
    }

    public ClickEvent() {
        super("Mouse Click Event Demo");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel targetPanel = new JPanel(new BorderLayout());
        targetPanel.setBackground(Color.LIGHT_GRAY);
        add(targetPanel);

        JLabel counterLabel = new JLabel("Clicks: 0", JLabel.CENTER);
        counterLabel.setFont(new Font("Arial", Font.BOLD, 24));
        targetPanel.add(counterLabel, BorderLayout.CENTER);

        targetPanel.addMouseListener(new MouseAdapter() {
            private int clickCount = 0;

            @Override
            public void mouseClicked(MouseEvent e) {
                clickCount++;
                counterLabel.setText("Clicks: " + clickCount);
            }
        });
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
