package V2Mutlithreaded;

public class VectorService {
    public static Vector dotProduct(Vector v1, double coefficient){
        return new Vector(v1.getX()*coefficient, v1.getY()*coefficient);
    }

    public static Vector dotProductX(Vector v1, double coefficient){
        return new Vector(v1.getX()*coefficient, v1.getY());
    }
    public static Vector dotProductY(Vector v1, double coefficient){
        return new Vector(v1.getX(), v1.getY()*coefficient);
    }
    public static Vector componentWiseMultiply(Vector v1, Vector v2){
        return new Vector(v1.getX()* v2.getX() , v1.getY() * v2.getY());
    }
    public static Vector addition(Vector v1, Vector v2){
        return new Vector(v1.getX() + v2.getX() , v1.getY() + v2.getY() );
    }
    public static Vector subtraction(Vector v1, Vector v2){
        return new Vector(v1.getX() - v2.getX() , v1.getY() - v2.getY() );
    }

    public static double distanceBetween2points(Vector v1, Vector v2){
        double dx = v2.getX() - v1.getX();
        double dy = v2.getY() - v1.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }
    public static boolean isPositionNotValid(Vector position){
        return position.getX() < 0 || position.getY() < 0 ;
    }
}
