import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MapGui {
    static int arrowrow;
    static int arrowcol;
    static int arrowchoice;
    static boolean delay = true;
    static int head = 3;

    static int catRow = 11;
    static int catCol = 11;
    static int catDirection = 2;
    static List<int[]> micePositions = new ArrayList<>();

    public static void logic() {
        JFrame frame = new JFrame("10 x 10 board");
        JPanel panel = new JPanel(new BorderLayout());
        JPanel gridpanel = new JPanel(new GridLayout(12, 11, 2, 2));
        panel.add(gridpanel, BorderLayout.CENTER);
        frame.add(panel);

        JPanel gamepad = new JPanel();
        gamepad.setLayout(new BoxLayout(gamepad, BoxLayout.X_AXIS));
        panel.add(gamepad, BorderLayout.SOUTH);

        JButton start = new JButton("Start");
        JButton stop = new JButton("Stop");
        JLabel rowlabel = new JLabel("Row: ");
        JLabel collabel = new JLabel("Col: ");
        JTextField rowText = new JTextField(3);
        JTextField colText = new JTextField(3);
        JButton up = new JButton("Up");
        JButton down = new JButton("Down");
        JButton right = new JButton("Right");
        JButton left = new JButton("Left");
        left.addActionListener(_ -> {
            frame.dispose();
            HighScore game = new HighScore();
            game.layout();
        });
        gamepad.add(start);
        gamepad.add(stop);
        gamepad.add(rowlabel);
        gamepad.add(rowText);
        gamepad.add(collabel);
        gamepad.add(colText);
        gamepad.add(up);
        gamepad.add(down);
        gamepad.add(right);
        gamepad.add(left);

        frame.setSize(640, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        rowText.addActionListener(e -> arrowrow = Integer.parseInt(rowText.getText()));
        colText.addActionListener(e -> arrowcol = Integer.parseInt(colText.getText()));
        up.addActionListener(e -> arrowchoice = 2);
        right.addActionListener(e -> arrowchoice = 3);
        down.addActionListener(e -> arrowchoice = 4);

        JPanel[][] panels = new JPanel[15][15];
        JLabel[][] labels = new JLabel[15][15];
        for (int row = 0; row < 12; row++) {
            for (int col = 0; col < 12; col++) {
                JPanel newPanel = new JPanel(new BorderLayout());
                gridpanel.add(newPanel);
                panels[row][col] = newPanel;

                JLabel label = new JLabel("" + (row * 10 + col));
                label.setHorizontalAlignment(SwingConstants.CENTER);
                newPanel.add(label);
                labels[row][col] = label;

                newPanel.setBackground((row + col) % 2 == 0 ? Color.CYAN : Color.YELLOW);
            }
        }

        frame.setVisible(true);

        ImageIcon icon = new ImageIcon("D:\\DOWNLOADS\\rat.jpeg");
        Image scaledimage = icon.getImage();
        scaledimage = scaledimage.getScaledInstance(50,32, Image.SCALE_SMOOTH);
        icon = new ImageIcon(scaledimage);
        ImageIcon houseicon = new ImageIcon("D:\\DOWNLOADS\\hosue.jpeg");
        Image scaledhouse = houseicon.getImage();
        scaledhouse = scaledhouse.getScaledInstance(50,32, Image.SCALE_SMOOTH);
        houseicon = new ImageIcon(scaledhouse);

        ImageIcon arrowup = new ImageIcon("D:\\DOWNLOADS\\up.jpeg");
        Image scaledarrowup = arrowup.getImage();
        scaledarrowup = scaledarrowup.getScaledInstance(50,32, Image.SCALE_SMOOTH);
        arrowup = new ImageIcon(scaledarrowup);

        ImageIcon arrowright = new ImageIcon("D:\\DOWNLOADS\\right.jpeg");
        Image scaledarrowright = arrowright.getImage();
        scaledarrowright = scaledarrowright.getScaledInstance(50,32, Image.SCALE_SMOOTH);
        arrowright = new ImageIcon(scaledarrowright);

        ImageIcon arrowdown = new ImageIcon("D:\\DOWNLOADS\\down.jpeg");
        Image scaledarrowdown = arrowdown.getImage();
        scaledarrowdown = scaledarrowdown.getScaledInstance(50,32, Image.SCALE_SMOOTH);
        arrowdown = new ImageIcon(scaledarrowdown);

        ImageIcon arrowleft = new ImageIcon("D:\\DOWNLOADS\\left.jpeg");
        Image scaledarrowleft = arrowleft.getImage();
        scaledarrowleft = scaledarrowleft.getScaledInstance(50,32, Image.SCALE_SMOOTH);
        arrowleft = new ImageIcon(scaledarrowleft);

        ImageIcon caticon = new ImageIcon("D:\\DOWNLOADS\\cat.jpeg");
        Image scaledcat = caticon.getImage();
        scaledcat = scaledcat.getScaledInstance(50, 32, Image.SCALE_SMOOTH);
        caticon = new ImageIcon(scaledcat);

        int houserow = 7, housecol = 5;
        labels[houserow][housecol].setIcon(houseicon);
        panels[0][7].setBackground(Color.BLACK);
        panels[5][6].setBackground(Color.BLACK);
        panels[3][2].setBackground(Color.BLACK);
        panels[2][3].setBackground(Color.BLACK);
        panels[4][2].setBackground(Color.BLACK);

        final int[] y = new int[1];
        int z;
        final int[] l = new int[1];
        final int[] k = new int[1];
        y[0] =z= l[0] = k[0] =0;

        for(int j = 0; j < 5; j++)
        {
            labels[y[0]][z].setIcon(icon);
            panels[y[0]][z].removeAll();
            panels[y[0]][z].add(labels[y[0]][z]);
            panels[y[0]][z].revalidate();
            panels[y[0]][z].repaint();
            z++;
        }

        labels[catRow][catCol].setIcon(caticon);

        final int[] tailhead = {3};
        boolean[] flag = {true};

        start.addActionListener(e -> delay = false);

        final int[] finalZ = {z};
        ImageIcon finalArrowleft = arrowleft;
        ImageIcon finalArrowup = arrowup;
        ImageIcon finalArrowright = arrowright;
        ImageIcon finalArrowdown = arrowdown;
        ImageIcon finalIcon = icon;
        ImageIcon finalCaticon = caticon;

        Timer timer = new Timer(150, e -> {
            if (flag[0] && !delay) {

                if (arrowchoice == 1) labels[arrowrow][arrowcol].setIcon(finalArrowleft);
                else if (arrowchoice == 2) labels[arrowrow][arrowcol].setIcon(finalArrowup);
                else if (arrowchoice == 3) labels[arrowrow][arrowcol].setIcon(finalArrowright);
                else if (arrowchoice == 4) labels[arrowrow][arrowcol].setIcon(finalArrowdown);

                labels[y[0]][finalZ[0]].setIcon(finalIcon);
                panels[y[0]][finalZ[0]].revalidate();
                panels[y[0]][finalZ[0]].repaint();

                labels[k[0]][l[0]].setIcon(null);
                panels[k[0]][l[0]].revalidate();
                panels[k[0]][l[0]].repaint();

                if (head == 1 && (y[0] == 0 || panels[y[0] -1][finalZ[0]].getBackground().equals(Color.BLACK))) head = 3;
                if (head == 2 && (finalZ[0] == 0 || panels[y[0]][finalZ[0] -1].getBackground().equals(Color.BLACK))) head = 1;
                if (head == 3 && (finalZ[0] == 11 || panels[y[0]][finalZ[0] +1].getBackground().equals(Color.BLACK))) head = 4;
                if (head == 4 && (y[0] == 11 || panels[y[0] +1][finalZ[0]].getBackground().equals(Color.BLACK))) head = 2;

                if (y[0] == arrowrow && finalZ[0] == arrowcol) {
                    if (arrowchoice == 1) head = 2;
                    if (arrowchoice == 2) head = 1;
                    if (arrowchoice == 3) head = 3;
                    if (arrowchoice == 4) head = 4;
                }
                if (head == 1) y[0]--;
                if (head == 2) finalZ[0]--;
                if (head == 3) finalZ[0]++;
                if (head == 4) y[0]++;

                if (tailhead[0] == 1 && (k[0] == 0 || panels[k[0] -1][l[0]].getBackground().equals(Color.BLACK))) tailhead[0] = 3;
                if (tailhead[0] == 2 && (l[0] == 0 || panels[k[0]][l[0] -1].getBackground().equals(Color.BLACK))) tailhead[0] = 1;
                if (tailhead[0] == 3 && (l[0] == 11 || panels[k[0]][l[0] +1].getBackground().equals(Color.BLACK))) tailhead[0] = 4;
                if (tailhead[0] == 4 && (k[0] == 11 || panels[k[0] +1][l[0]].getBackground().equals(Color.BLACK))) tailhead[0] = 2;

                if (k[0] == arrowrow && l[0] == arrowcol) {
                    if (arrowchoice == 1) tailhead[0] = 2;
                    if (arrowchoice == 2) tailhead[0] = 1;
                    if (arrowchoice == 3) tailhead[0] = 3;
                    if (arrowchoice == 4) tailhead[0] = 4;
                }
                if (tailhead[0] == 1) k[0]--;
                if (tailhead[0] == 2) l[0]--;
                if (tailhead[0] == 3) l[0]++;
                if (tailhead[0] == 4) k[0]++;

                if ( (y[0] == houserow && finalZ[0] == housecol)) {
                    head =0;
                    labels[y[0]][finalZ[0]].setIcon(null);
                    panels[y[0]][finalZ[0]].repaint();
                }
                if ( (k[0] == houserow && l[0] == housecol)) {
                    flag[0] = false;
                    labels[k[0]][l[0]].setIcon(null);
                    panels[k[0]][l[0]].repaint();
                }

                micePositions.clear();
                micePositions.add(new int[]{y[0], finalZ[0]});

                int[] targetMouse = CatPathfinding.findClosestMouse(catRow, catCol, micePositions);

                if (targetMouse != null) {
                    labels[catRow][catCol].setIcon(null);
                    panels[catRow][catCol].revalidate();
                    panels[catRow][catCol].repaint();

                    catDirection = CatPathfinding.getNextDirection(catRow, catCol, targetMouse[0], targetMouse[1], panels);

                    if (catDirection == 1 && catRow > 0 && !panels[catRow-1][catCol].getBackground().equals(Color.BLACK)) {
                        catRow--;
                    } else if (catDirection == 2 && catCol > 0 && !panels[catRow][catCol-1].getBackground().equals(Color.BLACK)) {
                        catCol--;
                    } else if (catDirection == 3 && catCol < 11 && !panels[catRow][catCol+1].getBackground().equals(Color.BLACK)) {
                        catCol++;
                    } else if (catDirection == 4 && catRow < 11 && !panels[catRow+1][catCol].getBackground().equals(Color.BLACK)) {
                        catRow++;
                    }

                    labels[catRow][catCol].setIcon(finalCaticon);
                    panels[catRow][catCol].revalidate();
                    panels[catRow][catCol].repaint();

                    if (CatPathfinding.checkCollision(catRow, catCol, micePositions)) {
                        JOptionPane.showMessageDialog(frame, "Game Over! Cat caught the mouse!");
                        DetailGui.score -= 1000;
                        frame.dispose();
                        HighScore game = new HighScore();
                        game.layout();
                    }
                }
            }
        });
        timer.start();
    }
}