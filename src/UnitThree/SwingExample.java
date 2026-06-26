package UnitThree;

import javax.swing.*;

public class SwingExample {
    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setTitle("My Application ");
        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);


        JLabel label = new JLabel("Hello World");


        frame.add(label);
        frame.setVisible(true);

    }
}
