import javax.swing.*;
import java.util.concurrent.atomic.AtomicReference;

public class DetailGui {

    JFrame frame;
    JPanel panel;

    static String name;
    static int score;

    public DetailGui () {

        frame = new JFrame("Chu Chu Rocket");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   //constructor initializing the frame and main panel
        frame.setSize(400,150);

        panel = new JPanel();
        panel.setLayout(null);
    }

    public void detail () {

        JLabel label = new JLabel("Enter Name: ");
        label.setBounds(10,20,80,30);
        panel.add(label);

        JTextField text = new JTextField();
        text.setBounds(100,20, 200, 30);
        panel.add(text);

        JButton button = new JButton("Enter");
        button.setBounds(150,80,70,30);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        panel.add(button);

        button.addActionListener(_ -> {

            name = text.getText();
            score = 5000;

            frame.dispose();

            MapGui game = new MapGui();
            game.logic();
        });


        frame.add(panel);
        frame.setVisible(true);
    }

}
