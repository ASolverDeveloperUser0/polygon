public class SCoordinate {
    double x;
    double y;
    double z;
    final double d = 1.0;
    public SCoordinate(double x, double y, double z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Coordinate CanvasCoordinate(){
        return new Coordinate((int) Math.round((x * d / z) * 100), (int) Math.round((y * d / z) * 100));
    } // сто - это коэффицент сколько пикселей содержится в единице трехмерного пространства

    public SCoordinate sum(SCoordinate P){
        return new SCoordinate(x + P.x, y + P.y, z + P.z);
    }

    public SCoordinate scaling(int scalar){
        return new SCoordinate(x * scalar, y * scalar, z * scalar);
    }

    private SCoordinate PointAtCanvas(SCoordinate V){ // считает проекцию точек
        return new SCoordinate(V.x * d / V.z, V.y * d / V.z, d);
    }
}
