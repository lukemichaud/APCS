public class Circle {
    private double radius;


    public Circle(){
        radius = 1;
    }
    public Circle(double x){
        radius = x;
    }

    public double calcArea(){
        return (radius*radius)*Math.PI;
    }




}
