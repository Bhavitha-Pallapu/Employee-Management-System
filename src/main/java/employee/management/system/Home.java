package employee.management.system;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Home extends JFrame implements ActionListener {

    private static final int WINDOW_WIDTH = 1120;
    private static final int WINDOW_HEIGHT = 630;

    private final JButton addButton;
    private final JButton viewButton;
    private final JButton updateButton;
    private final JButton removeButton;

    public Home() {
        super("Employee Management System");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        JLabel background = createBackground();
        add(background);

        JLabel heading = createHeading();
        background.add(heading);

        addButton = createButton("Add Employee", 650, 80);
        viewButton = createButton("View Employees", 820, 80);
        updateButton = createButton("Update Employee", 650, 140);
        removeButton = createButton("Remove Employee", 820, 140);

        background.add(addButton);
        background.add(viewButton);
        background.add(updateButton);
        background.add(removeButton);

        setVisible(true);
    }

    private JLabel createBackground() {
        ImageIcon originalIcon =
                new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
        Image scaledImage =
                originalIcon.getImage().getScaledInstance(
                        WINDOW_WIDTH,
                        WINDOW_HEIGHT,
                        Image.SCALE_SMOOTH);

        JLabel background = new JLabel(new ImageIcon(scaledImage));
        background.setBounds(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);
        return background;
    }

    private JLabel createHeading() {
        JLabel heading =
                new JLabel("Employee Management System", SwingConstants.CENTER);
        heading.setBounds(620, 20, 400, 40);
        heading.setFont(new Font("Raleway", Font.BOLD, 25));
        return heading;
    }

    private JButton createButton(String text, int x, int y) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 150, 40);
        button.addActionListener(this);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        setVisible(false);

        if (event.getSource() == addButton) {
            new AddEmployee();
        } else if (event.getSource() == viewButton
                || event.getSource() == updateButton) {
            new ViewEmployee();
        } else if (event.getSource() == removeButton) {
            new RemoveEmployee();
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(Home::new);
    }
}
