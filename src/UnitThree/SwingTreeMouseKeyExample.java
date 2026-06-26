package UnitThree;
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;
import java.awt.event.*;

public class SwingTreeMouseKeyExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Tree and Events");
        frame.setSize(700, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        //  LEFT SIDE (JTree)
        DefaultMutableTreeNode root =
                new DefaultMutableTreeNode("Programming");

        DefaultMutableTreeNode java = new DefaultMutableTreeNode("Java");
        java.add(new DefaultMutableTreeNode("Swing"));
        java.add(new DefaultMutableTreeNode("JDBC"));

        DefaultMutableTreeNode web = new DefaultMutableTreeNode("Web");
        web.add(new DefaultMutableTreeNode("HTML"));
        web.add(new DefaultMutableTreeNode("CSS"));

        root.add(java);
        root.add(web);

        JTree tree = new JTree(root);


        JScrollPane treeScroll = new JScrollPane(tree);
        treeScroll.setPreferredSize(new Dimension(200, 0));

        // CENTER PANEL
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 248, 255));
        panel.setLayout(null);

        JLabel label = new JLabel("Click or Type Here");
        label.setBounds(50, 30, 300, 30);
        panel.add(label);

        JTextField textField = new JTextField();
        textField.setBounds(50, 80, 300, 30);
        panel.add(textField);

        JButton button = new JButton("Click Me");
        button.setBounds(50, 130, 120, 35);
        panel.add(button);

        //  MOUSE EVENT
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                label.setText("Mouse Clicked at: "
                        + e.getX() + ", " + e.getY());
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                panel.setBackground(
                        new Color(220, 255, 220));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                panel.setBackground(new Color(240, 248, 255));
            }
        });

        //  KEYBOARD EVENT
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                label.setText("Typing: " + textField.getText());
            }

            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    label.setText("ENTER pressed: " +
                            textField.getText());
                }
            }
        });

        //  BUTTON EVENT
        button.addActionListener(e -> {
            label.setText("Button Clicked!");
            JOptionPane.showMessageDialog(frame,
                    "You clicked the button!",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // TREE EVENT
        tree.addTreeSelectionListener(e -> {
            String selected =
                    tree.getLastSelectedPathComponent()
                            .toString();
            label.setText("Selected: " + selected);
        });

        // ADD TO FRAME
        frame.add(treeScroll, BorderLayout.WEST);
        frame.add(panel, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}
