package String;
import java.util.Scanner;
public class s3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your first name: ");
        String firstName = sc.next();

        System.out.println("Enter your last name: ");
        String lastname = sc.nextLine();

        System.out.println("firstname: "+ firstName+ " and lastname: "+lastname);
    }
}