package prac22;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CalculatorView extends JFrame {
    private final JTextField display = new JTextField();
    private final JButton[] buttons;

    public CalculatorView() {
        super("MyCalculator (RPN)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(340, 420);
        setLayout(new BorderLayout(8, 8));

        display.setFont(new Font("Arial", Font.PLAIN, 22));
        display.setPreferredSize(new Dimension(320, 55));
        add(display, BorderLayout.NORTH);

        String[] labels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "+", "=",
                "Space", "C"
        };

        JPanel gridPanel = new JPanel(new GridLayout(4, 4, 6, 6));
        buttons = new JButton[labels.length];

        for (int i = 0; i < 16; i++) {
            buttons[i] = new JButton(labels[i]);
            buttons[i].setFont(new Font("Arial", Font.PLAIN, 18));
            gridPanel.add(buttons[i]);
        }

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 6, 6));
        buttons[16] = new JButton(labels[16]);
        buttons[17] = new JButton(labels[17]);
        buttons[16].setFont(new Font("Arial", Font.PLAIN, 16));
        buttons[17].setFont(new Font("Arial", Font.PLAIN, 16));
        bottomPanel.add(buttons[16]);
        bottomPanel.add(buttons[17]);

        add(gridPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    public String getExpression() {
        return display.getText();
    }

    public void setDisplay(String text) {
        display.setText(text);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    public void addButtonListener(ActionListener listener) {
        for (JButton btn : buttons) {
            btn.addActionListener(listener);
        }
    }
}

