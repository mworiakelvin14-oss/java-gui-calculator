import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener, KeyListener {

    JTextField display;
    double num1 = 0, num2 = 0, result = 0;
    char operator;

    Calculator() {
        setTitle("Professional Calculator");
        setSize(340, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(30, 30, 30));

        display = new JTextField();
        display.setBounds(20, 20, 280, 60);
        display.setFont(new Font("Segoe UI", Font.BOLD, 24));
        display.setBackground(new Color(50, 50, 50));
        display.setForeground(Color.WHITE);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(BorderFactory.createEmptyBorder());
        display.addKeyListener(this);
        add(display);

        String[] buttons = {
            "C","⌫","/","*",
            "7","8","9","-",
            "4","5","6","+",
            "1","2","3","=",
            "0","."
        };

        int x = 20, y = 100;

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setBounds(x, y, 60, 60);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
            btn.setFocusPainted(false);

            // Styling
            if (text.equals("=")) {
                btn.setBackground(new Color(0, 120, 215));
                btn.setForeground(Color.WHITE);
            } else if (text.equals("C") || text.equals("⌫")) {
                btn.setBackground(new Color(200, 60, 60));
                btn.setForeground(Color.WHITE);
            } else if ("+-*/".contains(text)) {
                btn.setBackground(new Color(255, 149, 0));
                btn.setForeground(Color.WHITE);
            } else {
                btn.setBackground(new Color(70, 70, 70));
                btn.setForeground(Color.WHITE);
            }

            btn.addActionListener(this);
            add(btn);

            x += 70;
            if (x > 280) {
                x = 20;
                y += 70;
            }
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            if ((cmd.charAt(0) >= '0' && cmd.charAt(0) <= '9') || cmd.equals(".")) {
                display.setText(display.getText() + cmd);

            } else if (cmd.equals("C")) {
                display.setText("");
                num1 = num2 = result = 0;

            } else if (cmd.equals("⌫")) {
                String text = display.getText();
                if (!text.isEmpty()) {
                    display.setText(text.substring(0, text.length() - 1));
                }

            } else if (cmd.equals("=")) {
                num2 = Double.parseDouble(display.getText());

                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/':
                        if (num2 == 0) {
                            display.setText("Error");
                            return;
                        }
                        result = num1 / num2;
                        break;
                }

                display.setText(String.valueOf(result));
                num1 = result;

            } else {
                num1 = Double.parseDouble(display.getText());
                operator = cmd.charAt(0);
                display.setText("");
            }

        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    //  Keyboard Support
    public void keyTyped(KeyEvent e) {
        char key = e.getKeyChar();

        if ((key >= '0' && key <= '9') || key == '.') {
            display.setText(display.getText() + key);
        } else if (key == '\n') {
            calculate();
        } else if ("+-*/".indexOf(key) >= 0) {
            setOperator(key);
        }
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
            String text = display.getText();
            if (!text.isEmpty()) {
                display.setText(text.substring(0, text.length() - 1));
            }
        }
    }

    public void keyReleased(KeyEvent e) {}

    private void calculate() {
        try {
            num2 = Double.parseDouble(display.getText());

            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 == 0) {
                        display.setText("Error");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            display.setText(String.valueOf(result));
            num1 = result;

        } catch (Exception e) {
            display.setText("Error");
        }
    }

    private void setOperator(char op) {
        try {
            num1 = Double.parseDouble(display.getText());
            operator = op;
            display.setText("");
        } catch (Exception e) {
            display.setText("Error");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}