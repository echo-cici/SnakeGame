import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class board extends JPanel implements ActionListener {

    int ge = 15;        // 格子大小
    int hang = 20;      // 20行
    int lie = 30;       // 30列
    int kuan = lie * ge;
    int gao= hang * ge;

    ArrayList<int[]> snake;
    int[] food;
    int fangXiang;      // 0右 1左 2上 3下

    Timer dingShiQi;
    Random suiJi;

    public board() {
        setPreferredSize(new Dimension(kuan, gao));
        setBackground(Color.BLACK);
        setFocusable(true);

        suiJi = new Random();

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                int k = e.getKeyCode();
                if (k == KeyEvent.VK_RIGHT && fangXiang != 1) fangXiang = 0;
                if (k == KeyEvent.VK_LEFT && fangXiang != 0) fangXiang = 1;
                if (k == KeyEvent.VK_UP && fangXiang != 3) fangXiang = 2;
                if (k == KeyEvent.VK_DOWN && fangXiang != 2) fangXiang = 3;
            }
        });

        start();
    }

    void start() {
        snake = new ArrayList<>();
        snake.add(new int[]{10, 16});  // 头
        snake.add(new int[]{9, 16});
        snake.add(new int[]{8, 16});   // 尾

        fangXiang = 0;

        // 随机放食物
        while (true) {
            int x = suiJi.nextInt(lie);
            int y = suiJi.nextInt(hang);
            boolean zaiShe = false;
            for (int[] p : snake) {
                if (p[0] == x && p[1] == y) {
                    zaiShe = true;
                    break;
                }
            }
            if (!zaiShe) {
                food = new int[]{x, y};
                break;
            }
        }

        dingShiQi = new Timer(200, this);
        dingShiQi.start();
    }

    public void actionPerformed(ActionEvent e) {
        // 移动
        int[] tou = snake.get(0);
        int xinX = tou[0];
        int xinY = tou[1];

        if (fangXiang == 0) xinX++;
        if (fangXiang == 1) xinX--;
        if (fangXiang == 2) xinY--;
        if (fangXiang == 3) xinY++;

        snake.add(0, new int[]{xinX, xinY});

        // 吃到食物？
        if (xinX == food[0] && xinY == food[1]) {
            // 放新食物
            while (true) {
                int x = suiJi.nextInt(lie);
                int y = suiJi.nextInt(hang);
                boolean zaiShe = false;
                for (int[] p : snake) {
                    if (p[0] == x && p[1] == y) {
                        zaiShe = true;
                        break;
                    }
                }
                if (!zaiShe) {
                    food = new int[]{x, y};
                    break;
                }
            }
        } else {
            snake.remove(snake.size() - 1);
        }

        // 检查撞墙
        tou = snake.get(0);
        if (tou[0] < 0 || tou[0] >= lie || tou[1] < 0 || tou[1] >= hang) {
            System.exit(0);  // 直接退出
        }

        // 检查撞自己
        for (int i = 1; i < snake.size(); i++) {
            int[] p = snake.get(i);
            if (tou[0] == p[0] && tou[1] == p[1]) {
                System.exit(0);
            }
        }

        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 画蛇
        g.setColor(Color.WHITE);
        for (int[] p : snake) {
            g.fillRect(p[0] * ge, p[1] * ge, ge-1, ge-1);
        }

        // 画食物
        if (food!= null) {
            g.setColor(Color.GRAY);
            g.fillRect(food[0] * ge, food[1] * ge, ge-1, ge-1);
        }
    }
}