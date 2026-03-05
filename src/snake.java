import javax.swing.*;

public class snake extends JFrame {

    public snake() {
        setTitle("贪吃蛇");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        board hb = new board();
        add(hb);

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new snake().setVisible(true);
    }
}




