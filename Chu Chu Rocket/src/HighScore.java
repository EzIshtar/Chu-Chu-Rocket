import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class HighScore {

    JFrame frame;               //making all the frames and panels
    JPanel panel;
    JPanel panelName;
    JPanel panelScore;
    JLabel label;

    LeaderBoard lb = new LeaderBoard();
    DetailGui dg = new DetailGui();  //getting the leaderboard class stuff

    public HighScore () {

        frame = new JFrame("Chu Chu Rocket");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   //constructor initializing the frame and main panel
        frame.setSize(640,480);

        panel = new JPanel();
        panel.setLayout(null);
    }

    public void layout() {      //main stuff

        panelName = new JPanel();       //making a new panel and setting it to box layout and print on Y_AXIS
        BoxLayout boxlayout = new BoxLayout(panelName, BoxLayout.Y_AXIS);   //so all names can print vertically
        panelName.setLayout(boxlayout);

        panelScore = new JPanel();      //same here
        BoxLayout boxlayout1 = new BoxLayout(panelScore, BoxLayout.Y_AXIS);
        panelScore.setLayout(boxlayout1);

        String[] name = {"Rahil", "Jeanne", "Muneeb","Rabeez","Sakura","Naruto","Kakashi","Sasuke","Minato","Tsunade"};
        int[] score = {50,1000,200,300,150,250,650,900,370,870}; //hardcoding initial names and scores
        for(int i = 0; i < 10; i++) {
            lb.addScore(name[i],score[i]);  //adding them to the link list
        }

        lb.addScore(DetailGui.name,DetailGui.score);

        lb.cocktailSort();      //sorting them
        LeaderBoard.Node temp = lb.head;

        while(temp != null){

            label = new JLabel(temp.name);      //making a new label and using it to print on panel name
            panelName.add(label);               //by getting it's data from linklist

            label = new JLabel(String.valueOf(temp.score)); //same here
            panelScore.add(label);

            temp = temp.next;   //moving forward in link list
        }

        panelName.setBounds(180,150,60,170);    //setting both panels x and y axis
        panelScore.setBounds(440,150,30,170);
        panelName.setOpaque(false);         //so both are transparent and only text are visible
        panelScore.setOpaque(false);
        panel.add(panelName);       //adding them both to main panel
        panel.add(panelScore);

        JLabel head = new JLabel("High Score");         //printing high score in main panel
        head.setBounds(260,70,70,30);
        panel.add(head);

        JButton back = new JButton("Back");             //same with button
        back.setBounds(260,370,100,30);
        back.setContentAreaFilled(false);
        back.setFocusPainted(false);
        panel.add(back);

        back.addActionListener(_ -> {       //so when clicked it go back to main menu
            frame.dispose();
            ShowGui game = new ShowGui();
            game.show();
        });

        ImageIcon image = new ImageIcon("D:\\DOWNLOADS\\tchuchu.png");      //image
        JLabel label = new JLabel(image);
        label.setBounds(0,0,640,480);
        panel.add(label);

        frame.add(panel);       //adding main panel to frame
        frame.setVisible(true);

    }

}
