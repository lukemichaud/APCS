import java.util.Scanner;
public class assignment1a {

    public static void main(String[] args) throws Exception {

        Scanner s1 = new Scanner(System.in);
        System.out.print("enter name: ");
        String name = s1.nextLine();
        System.out.println("Hello " + name + ", welcome to APCSA");

        System.out.print("enter name one: ");
        String name1 = s1.nextLine();
        System.out.print("enter name two: ");
        String name2 = s1.nextLine();
        System.out.print("enter name three: ");
        String name3 = s1.nextLine();

        System.out.println(name1 + ", " + name2 + ", " + name3);

        System.out.print("enter weight: ");
        double weight = s1.nextDouble();
        
        System.out.println("Weight on Mercury: " + (weight * 0.4));
        System.out.println("Weight on Venus: " + (weight * 0.9));
        System.out.println("Weight on Mars: " + (weight * 0.38));
        System.out.println("Weight on Jupiter: " + (weight * 2.3));
        System.out.println("Weight on Saturn: " + (weight * 1.1));
        System.out.println("Weight on Uranus: " + (weight * 0.92));
        System.out.println("Weight on Neptune: " + (weight * 1.2));

        System.out.print("enter number of seconds: ");
        int total = s1.nextInt();
        int hours = total/3600;
        int minutes = (total%3600)/60;
        int seconds = total%60;

        System.out.println("This is equal to " + hours + " hours, " + minutes + " minutes, and " + seconds + " seconds.");



        s1.close();
    }

}
