package gui.swing;

import java.awt.*;
import javax.swing.*;

public class SwingAccumulator extends JFrame {
    private JTextField tfInput, tfOutput;
    private int sum = 0;

    public SwingAccumulator() {
        Container cp = getContentPane();
        cp.setLayout(new GridLayout(2, 2));
        cp.add(new JLabel("Enter an Integer: "));
        tfInput = new JTextField(10);
        cp.add(tfInput);
        tfInput.addActionListener(evt -> {
            sum += Integer.parseInt(tfInput.getText());
            tfInput.setText("");
            tfOutput.setText(sum + "");
        });

        cp.add(new JLabel("The Accumulated Sum is: "));
        tfOutput = new JTextField(10);
        tfOutput.setEditable(false);
        cp.add(tfOutput);

        setTitle("Swing Accumulator");
        setSize(350, 120);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) { new SwingAccumulator(); }
}