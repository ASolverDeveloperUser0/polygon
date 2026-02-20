import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Polygon extends JComponent {
    JFrame frame;
   private final BufferedImage bufferedImage;

    public Polygon(JFrame frame){
        bufferedImage = new BufferedImage(800, 800, BufferedImage.TYPE_INT_ARGB);
        this.frame = frame;
        frame.add(this);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        if (bufferedImage != null){
            g.translate(400,400);
            g.drawImage(bufferedImage, 0,0,frame.getWidth(), frame.getHeight(), null);
            repaint();
        }
    }

    public void drawLine(Coordinate P0, Coordinate P1, Color color){
        int dx = P1.x - P0.x; // приращения по x и y
        int dy = P1.y - P0.y;
        if (Math.abs(dx) > Math.abs(dy)){ // если значений x больше чем y т.е. прямая ближе к горизонтальной
            if (P0.x > P1.x){
                // поменяем их местами для избежания отрицательного значения приращения
                Coordinate temp = P0;
                P0 = P1;
                P1 = temp;
            }
            ArrayList<Integer> ys = interpolate(P0.x, P0.y, P1.x, P1.y);

            for (int x = P0.x; x < P1.x; x+= 1){ // отрисовываем прямую попиксельно
                bufferedImage.setRGB(x,ys.get(x - P0.x),color.getRGB());
                this.paint(bufferedImage.getGraphics());
            }
        } else {
            if (P0.y > P1.y){
                Coordinate temp = P0;
                P0 = P1;
                P1 = temp; // меняем местами для избежания отрицательного приращения
            }
            ArrayList<Integer> xs = interpolate(P0.y, P0.x, P1.y, P1.x); // поменял x с y местами для функции вида f(y)

            for (int y = P0.y; y < P1.y; y+= 1){ // отрисовываем прямую попиксельно
                bufferedImage.setRGB(xs.get(y - P0.y), y ,color.getRGB());
                this.paint(bufferedImage.getGraphics());
            }
        }
    }

    public void drawTriangle(Coordinate P0, Coordinate P1, Coordinate P2, Color color){
        drawLine(P0, P1, color);
        drawLine(P1, P2, color);
        drawLine(P2, P0, color);
    }

    private ArrayList<Integer> interpolate(int i0, int d0, int i1, int d1){ //создадим абстрактный случай линейной функции
        if (i0 == i1){
            return new ArrayList<>(d0); // особый случай когда наша прямая это точка
        }
        ArrayList<Integer> values = new ArrayList<>(); // создаём массив значений функции которые мы получаем на выходе
        double a = (double) (d1 - d0) / (i1 - i0); // считаем приращение
        double d = d0; // для того чтобы начать нашу прямую за y ( d ) мы принимаем начальную точку прямой
        int index = 0;
        for(int i = i0; i< i1; i+= 1){
            values.add(index,type_to_canvas(d));
            d = d + a; // затем считаем все значения y в этом случае d  и считаем значение x или же i
            index++;//нужно привести d в нужный вид. Из сложения нескольких вещественных чисел должно получиться одно
        }
        return values;
    }

    private int type_to_canvas(double d){
        String s = Double.toString(d);
        int num = 0;
        for (int i = 0; i < s.length(); i++){
            if (s.charAt(i) == '.'){
                num = Integer.parseInt(s.substring(0,i));
                break;
            }
        }
        return num;
    }

    public void fillTriangle(Coordinate P0 ,Coordinate P1, Coordinate P2, Color color){
        if (P1.y < P0.y){
            Coordinate temp = P0;
            P0 = P1;
            P1 = temp; // меняем местами для избежания отрицательного приращения
        }
        if (P2.y < P0.y){
            Coordinate temp = P2;
            P2 = P0;
            P0 = temp; // меняем местами для избежания отрицательного приращения
        }
        if (P2.y < P1.y){
            Coordinate temp = P2;
            P2 = P1;
            P1 = temp; // меняем местами для избежания отрицательного приращения
        }
        ArrayList<Integer> x01 = interpolate(P0.y, P0.x, P1.y, P1.x); //создаём массив точек граней треугольника
        ArrayList<Integer> x12 = interpolate(P1.y, P1.x, P2.y, P2.x); // x с y поменяны местами для приведения interpolate в вид f(y)
        ArrayList<Integer> x02 = interpolate(P0.y, P0.x, P2.y, P2.x);

        ArrayList<Integer> x012 = unit(x01, x12);

        int m = x02.size() / 2; //назначаем левую и правую сторну путем анализа местоположения x
        ArrayList<Integer> x_left;
        ArrayList<Integer> x_right;
        if (x02.get(m) < x012.get(m)){
            x_left = x02;
            x_right = x012;
        } else {
            x_left = x012;
            x_right = x02;
        }

        for (int y = P0.y; y < P2.y; y+= 1){
            for (int x = x_left.get(y - P0.y); x < x_right.get(y - P0.y); x+=1){
                bufferedImage.setRGB(x,y, color.getRGB());
            }
        }
    }

    private ArrayList<Integer> unit(ArrayList<Integer> a1, ArrayList<Integer> a2){ // здесь возможна ошибка
        ArrayList<Integer> a3 = new ArrayList<>();
        a3.addAll(a1);
        a3.addAll(a2);
        return a3;
    }
}


