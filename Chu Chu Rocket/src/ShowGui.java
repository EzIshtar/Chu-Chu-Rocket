import javax.swing.*;
import java.awt.*;

public class ShowGui {

    JFrame frame;

    public ShowGui() {
        //all of this is understandable right?

        frame = new JFrame("Chu Chu Rocket"); //creating the frame with name
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //so program can close by pressing x
        frame.setSize(640, 480);

        JPanel panel1 = new JPanel();
        panel1.setLayout(null);

        JButton newGame = new JButton("Start Game");
        newGame.setBounds(230,300,100,30);
        newGame.setContentAreaFilled(false);
        newGame.setFocusPainted(false);
        panel1.add(newGame);

        newGame.addActionListener(_ -> {
            frame.dispose();
            DetailGui detail = new DetailGui();
            detail.detail();
        });

        JButton highScore = new JButton("High Score");
        highScore.setBounds(230,335,100,30);
        highScore.setContentAreaFilled(false);
        highScore.setFocusPainted(false);
        panel1.add(highScore);

        highScore.addActionListener(_ -> {
            frame.dispose();
            HighScore game = new HighScore();
            game.layout();
        });

        JButton quitGame = new JButton("Quit");
        quitGame.setBounds(230,370,100,30);
        quitGame.setContentAreaFilled(false);
        quitGame.setFocusPainted(false);
        panel1.add(quitGame);

        ImageIcon image = new ImageIcon("D:\\DOWNLOADS\\chuchu.jpg");
        JLabel label = new JLabel(image);
        label.setBounds(0,0,640,480);
        panel1.add(label);


        frame.add(panel1);
    }

    public void show() {
        frame.setVisible(true);
    }
}
