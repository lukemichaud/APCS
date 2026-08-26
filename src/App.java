import java.util.Scanner;

public class App {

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
        System.out.println("Enter your name:");
        String userName = s1.nextLine();
        System.out.println("hello " + userName);

        System.out.println("Enter your favorite number:");
        int favNum = s1.nextInt();
        System.out.println("Your favorite number is " + favNum);

        System.out.println("Enter your GPA:");
        double GPA = s1.nextDouble();
        System.out.println("Your GPA is " + GPA);

        System.out.println("Enter your last name:");
        s1.nextLine();
        String lastName = s1.nextLine();
        System.out.println("Your last name is " + lastName);
        s1.close();

    }
}
