package loops;

import java.util.Scanner;

public class l{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to print its table: ");
        int num = sc.nextInt();
        sc.close();

        for(int i = 1; i<=10; i++){
            System.out.println(i*num);
        }
    }
}