package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUICalculator extends JFrame implements ActionListener {

    JTextField display;

    double num1 = 0, num2 = 0;
    String operator = "";

    CalculatorEngine calc = new CalculatorEngine();

    public GUICalculator() {

        setTitle("GUI Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField("");
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "C", "0", "=", "+"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String cmd = ((JButton) e.getSource()).getText();

        if (cmd.matches("[0-9]")) {
            if (operator.isEmpty()) {
                num1 = num1 * 10 + Integer.parseInt(cmd);
            } else {
                num2 = num2 * 10 + Integer.parseInt(cmd);
            }
        }

        else if (cmd.matches("[+\\-*/]")) {
            operator = cmd;
        }

        else if (cmd.equals("C")) {
            num1 = 0;
            num2 = 0;
            operator = "";
            display.setText("");
        }

        else if (cmd.equals("=")) {

            double result = 0;

            switch (operator) {
                case "+":
                    result = calc.add(num1, num2);
                    break;
                case "-":
                    result = calc.subtract(num1, num2);
                    break;
                case "*":
                    result = calc.multiply(num1, num2);
                    break;
                case "/":
                    result = calc.divide(num1, num2);
                    break;
            }

            if (result == (long) result) {
                display.setText(String.valueOf((long) result));
            } else {
                display.setText(String.valueOf(result));
            }

            num1 = result;
            num2 = 0;
            operator = "";
        }
    }

    public static void main(String[] args) {
        new GUICalculator();
    }
}