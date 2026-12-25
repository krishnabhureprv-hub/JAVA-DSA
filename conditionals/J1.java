package conditionals;

import java.util.Scanner;

public class J1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age: ");
        int age = sc.nextInt();

        if(age < 18){
            System.out.println("you are minor");
        }else{
            System.out.println("adult");
        }


    }
}
