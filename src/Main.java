import javax.swing.*;
import java.awt.*;

public class Main {
  public static JFrame frame = new JFrame("ddd");

    public static void main(String[] args) {
        Polygon polygon = new Polygon(frame);
        frame.setSize(800,800);
        //frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        Stuff stuff = new Stuff();
        for (int i = 0 ; i < 8; i++) {
            polygon.drawTriangle(stuff.pln.get(i).v1, stuff.pln.get(i).v2, stuff.pln.get(i).v3, stuff.pln.get(i).c);
        }
    }
}
