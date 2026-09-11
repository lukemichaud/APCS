
import java.util.Scanner;

public class assignment1b {


public static void main(String[] args) throws Exception{

    Scanner s1 = new Scanner(System.in);
    System.out.println("Enter an adjective:");
    String adjective = s1.nextLine();
    System.out.println("Enter the name of a teacher at your school:");
    String teacher = s1.nextLine();
    System.out.println("Enter a song:");
    String song = s1.nextLine();
    System.out.println("Enter the name of your classmate");
    String student = s1.nextLine();
    System.out.println("Enter a verb-ed:");
    String verb = s1.nextLine();
    System.out.println("Enter an adverb:");
    String adverb = s1.nextLine();
    System.out.println("Enter another verb:");
    String verb2 = s1.nextLine();
    System.out.println();
    System.out.println("It was a " + adjective + " day in AP Computer Science A, when " + teacher + " burst in the doorway. They started singing " + song + " while " + student + verb + " with them. The whole class clapped as " + student + " did their signature dance move: the " + adverb + " " + verb2);
    s1.close();
}


}
