package geminiquestions.basictooops;
import java.util.Scanner;
import java.util.Random;

public class q6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        boolean active = true;
        while(active){
            int r = rand.nextInt(1,3);

            System.out.println("Enter your option: ");
            System.out.println("1] Rock");
            System.out.println("2] Paper");
            System.out.println("3] Scissors");
            System.out.println("4] Exit");
            int choice = sc.nextInt();
            System.out.println("System :"+r);
            if(choice == 1 && r == 1 || choice == 2 && r == 2 || choice ==3  && r ==3){
                System.out.println("Its a tie");
            }else if(choice == 1 && r ==2  || choice == 2 && r == 3 || choice == 3 && r==1){
                System.out.println("System wins");
            }else if(choice == 2 && r == 1 || choice == 3 && r ==2 || choice ==1 && r ==3){
                System.out.println("you won");
            }else if(choice == 4){
                active = false;
                System.out.println("game exited successfully");
            }else{
                System.out.println("Invalid input");
            }

        }
    }
}