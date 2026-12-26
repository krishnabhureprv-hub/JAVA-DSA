package loops.quest;
import java.util.Scanner;

public class q6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of ASCII triangle : ");
        int size = sc.nextInt();
        sc.close();

        
        for(int i = 1; i <= size; i++){
            int number = 64;
            for(int j =1; j<= i;j++){
                number +=1;
                System.out.print(" "+(char)number);
            }
            System.out.println();
        }

    }
}