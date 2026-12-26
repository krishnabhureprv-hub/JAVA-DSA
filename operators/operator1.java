import java.util.Scanner;

public class operator1{
    public static void main(String[] args){
        System.out.println(6+3);

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value 1: ");
        int a = sc.nextInt();

        System.out.println("Enter second value");
        int b = sc.nextInt();
        int sum = a+b;

        System.out.println("Sum : "+ sum);
    }
}