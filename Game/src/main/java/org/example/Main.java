package org.example;

import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main
{
    public static final int WIDTH = 700;
    public static final int HEIGHT = 700 ;
    public static final int Y = 100 ;
    public static final int X = 0 ;
    public static final int SQUARE_WIDTH = 30;
    public static final int SQUARE_HEIGHT = 30 ;
    private static boolean buttonClicked = false;
    private static JLabel timerLabel;
    private static JLabel pathExist;

    public static JLabel getPathExist() {
        return pathExist;
    }

    public static void setPathExist(JLabel pathExist) {
        Main.pathExist = pathExist;
    }

    public static JLabel getTimerLabel() {
        return timerLabel;
    }

    public static void setTimerLabel(JLabel timerLabel) {
        Main.timerLabel = timerLabel;
    }

    public boolean isButtonClicked() {
        return buttonClicked;
    }

    public void setButtonClicked(boolean buttonClicked) {
        this.buttonClicked = buttonClicked;
    }

    public static void main(String[] args)
    {

        JFrame window = new JFrame();
        window.setVisible(true);
        window.setExtendedState(JFrame.MAXIMIZED_BOTH);
        //window.setSize(800, 700);
        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.setLayout(null);

        MainScene mainScene = new MainScene(window.getWidth()-(int) (window.getHeight()*0.95)- 30,(int) (window.getHeight()*0.01), (int) (window.getHeight()*0.95), (int) (window.getHeight()*0.95));
        window.add(mainScene);

        /*JButton instruction = new JButton("i");
        window.add(instruction);
        instruction.setBounds(10 , 10 , 40 , 50);*/
        Font btnFont = new Font("Arial", Font.BOLD, 16);
        JButton checkIfPathExist = new JButton("Check Solution");
        window.add(checkIfPathExist);
        checkIfPathExist.setBounds(window.getWidth()/10,  window.getHeight()/4, 200, 40);
        checkIfPathExist.setFont(btnFont);
        checkIfPathExist.setBackground(new Color(70, 130, 180)); // כחול יפה
        checkIfPathExist.setForeground(Color.WHITE);
        checkIfPathExist.setFocusPainted(false);
        checkIfPathExist.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2, true));
        checkIfPathExist.setCursor(new Cursor(Cursor.HAND_CURSOR));


        JButton nextBoard = new JButton("Next Board");
        window.add(nextBoard);
        nextBoard.setFont(btnFont);
        nextBoard.setBackground(new Color(60, 179, 113)); // ירוק יפה
        nextBoard.setForeground(Color.WHITE);
        nextBoard.setFocusPainted(false);
        nextBoard.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2, true));
        nextBoard.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nextBoard.setBounds(checkIfPathExist.getX() + checkIfPathExist.getWidth()+10, checkIfPathExist.getY() , checkIfPathExist.getWidth() , checkIfPathExist.getHeight());
        nextBoard.addActionListener(e -> {
            fetchPointsAndUpdateScene(mainScene);
            pathExist.setText("");
        });
        pathExist = new JLabel();
        pathExist.setFont(new Font("Arial", Font.BOLD, 24));
        pathExist.setBounds(nextBoard.getX() - checkIfPathExist.getX() + 80 , nextBoard.getY() + nextBoard.getY()/5 , nextBoard.getWidth() , nextBoard.getHeight());
        window.add(pathExist);

        window.setVisible(true);
        //GameStart();
        System.out.println("Hello world!");
        fetchPointsAndUpdateScene(mainScene);
        checkIfPathExist.addActionListener((event)->
        {
            //List<Point> p1 = new ArrayList<>(); בדיקה שבמידה ואין מסלול הוא מדפיס על המסך את ההודעה
            //List<Point> path = PathFinder.findPath(p1, SQUARE_WIDTH-1, SQUARE_HEIGHT-1)  ;
            List<Point> path = PathFinder.findPath(mainScene.getPoints(), SQUARE_WIDTH-1, SQUARE_HEIGHT-1)  ;

            if (path.isEmpty())
            {
                SwingUtilities.invokeLater(() -> pathExist.setText("לא קיים מסלול"));
                System.out.println("אין מסלול מ-(0,0) ל-("+(SQUARE_WIDTH-1)+","+(SQUARE_HEIGHT-1)+")");
            } else {
                System.out.println("נמצא מסלול:");
                for (Point p : path) {
                    System.out.println("(" + p.getX() + "," + p.getY() + ")");
                    p.setColor(Color.GREEN);
                }
                mainScene.setPath(path);
                mainScene.repaint();
            }
        });
    }
    private static void fetchPointsAndUpdateScene(MainScene mainScene) {
        try {
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url("https://app.seker.live/fm1/get-points?width=" + SQUARE_WIDTH + "&height=" + SQUARE_HEIGHT)
                    .build();
            Response response = client.newCall(request).execute();
            String result = response.body().string();
            JSONArray arr = new JSONArray(result);

            List<Point> points = new ArrayList<>();
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                int x = obj.getInt("x");
                int y = obj.getInt("y");
                boolean white = obj.getBoolean("white");
                points.add(new Point(x, y, white, new Point(0, 0)));
            }

            Set<String> existing = new HashSet<>();
            for (Point p : points) existing.add(p.getX() + "," + p.getY());

            for (int x = 0; x < SQUARE_WIDTH; x++) {
                for (int y = 0; y < SQUARE_HEIGHT; y++) {
                    String key = x + "," + y;
                    if (!existing.contains(key)) {
                        points.add(new Point(x, y, false, new Point(0, 0)));
                    }
                }
            }

            mainScene.setPoints(points);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

   /*private static void GameStart()
    {
            new Thread(()->
            {
                int timer = 0;
                while (buttonClicked) {
                    int finalTimer = timer;
                    SwingUtilities.invokeLater(() -> timerLabel.setText(String.valueOf(finalTimer)));
                    System.out.println(timer);
                    timer++;
                    try
                    {
                        Thread.sleep(1000);
                    }catch (InterruptedException e)
                    {
                        throw new RuntimeException(e);
                    }

                }
            }).start();
        }*/
    }


