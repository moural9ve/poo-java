package projetos.project_um.scr.entities;

public class Triangulo {

    public double a;
    public double b;
    public double c;
    public double sP = semiPerimetro(a, b, c);

    public static double semiPerimetro(double x, double y, double z){
        double sP = (x+y+z)/2;
        return sP;
    }

    public static double areaTriangulo(double x,double y,double z, double sP){
        double area;
        area = Math.sqrt((sP*(sP-x)*(sP-y)*(sP*z)));
        return area;
    }
}
