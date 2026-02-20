import java.awt.*;
import java.util.ArrayList;

public class Stuff {
    ArrayList<Triangle> pln = new ArrayList<>();
    public Stuff(){
        pln.add(new Triangle(new SCoordinate(2, 1, 1), new SCoordinate(3, 1, 1),
                new SCoordinate(2, 0, 1), Color.BLACK));
        pln.add(new Triangle(new SCoordinate(2, 0, 1), new SCoordinate(3, 0, 1),
                new SCoordinate(3, 1, 1), Color.BLACK));

        pln.add(new Triangle(new SCoordinate(2, 1, 1), new SCoordinate(2, 1, 1.5),
                new SCoordinate(2, 0, 1.5), Color.BLACK));
        pln.add(new Triangle(new SCoordinate(2, 0, 1), new SCoordinate(2, 0, 1.5),
                new SCoordinate(2, 1, 1), Color.BLACK));

        pln.add(new Triangle(new SCoordinate(3, 1, 1), new SCoordinate(3, 1, 1.5),
                new SCoordinate(3, 0, 1.5), Color.BLACK));
        pln.add(new Triangle(new SCoordinate(3, 0, 1), new SCoordinate(3, 0, 1.5),
                new SCoordinate(3, 1, 1), Color.BLACK));

        pln.add(new Triangle(new SCoordinate(2, 1, 1.5), new SCoordinate(3, 1, 1.5),
                new SCoordinate(2, 0, 1.5), Color.BLACK));
        pln.add(new Triangle(new SCoordinate(2, 0, 1.5), new SCoordinate(3, 0, 1.5),
                new SCoordinate(3, 1, 1.5), Color.BLACK));
    }

    public void move(Model model, SCoordinate P){
        int index = 0;
        for (Triangle t : model.polygon){
            model.polygon.set(index, new Triangle(t.V1.sum(P),t.V2.sum(P), t.V3.sum(P), t.c));
            index ++;
        }
    }

    public void scaling(Model model, int scalar){
        int index = 0;
        for (Triangle t : model.polygon){
            model.polygon.set(index, new Triangle(t.V1.scaling(scalar),t.V2.scaling(scalar), t.V3.scaling(scalar), t.c));
            index ++;
        }
    }
}

class Triangle{
    SCoordinate V1;
    SCoordinate V2;
    SCoordinate V3;
    Coordinate v1;
    Coordinate v2;
    Coordinate v3;
    Color c;
    Triangle(SCoordinate v1, SCoordinate v2, SCoordinate v3, Color c){
        this.V1 = v1;
        this.V2 = v2;
        this.V3 = v3;
        this.v1 = v1.CanvasCoordinate();
        this.v2 = v2.CanvasCoordinate();
        this.v3 = v3.CanvasCoordinate();
        this.c = c;
    }
}

class Model{ // здесь создаются все фигуры и объекты в виде списка полигонов
    String name;
    ArrayList<Triangle> polygon; // позиция каждой модели - начало координат. Таким рбразом если задавать новые координаты
    // мы просто смещаем (с помощью move) этот объект
    public Model(String name, ArrayList<Triangle> polygon){
        this.name = name;
        this.polygon = polygon;
    }
}
