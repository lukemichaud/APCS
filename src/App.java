import java.util.Scanner;

public class App {

    public static void sum(int a, int b){

        System.out.println(a+b);

    }
    public static void main(String[] args) throws Exception {
        int x = 5;
        double y = 3.4;
        boolean z = true;
        char c = 'q';
        String s = "hello";
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(c);
        System.out.println(s);

        Scanner s1 = new Scanner(System.in);
        s1.close();

        System.out.println(Math.abs(-4));
        System.out.println(Math.pow(4,4));

        System.out.println(Math.random());//0-1 not including 1
        System.out.println((int)(Math.random()*7)+3);


        sum(1,2);
        
        

        Rectangle r1 = new Rectangle();
        System.out.println(r1.calcArea());
        Rectangle r2 = new Rectangle(6,7);
        System.out.println(r2.calcArea());

        Circle c1 = new Circle();
        Circle c2 = new Circle(10);
        System.out.println(c1.calcArea());
        System.out.println(c2.calcArea());

        System.out.println(r2.getLength());
        r2.setLength(30);
        System.out.println(r2.calcArea());
    }
}
