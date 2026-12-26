package loops.quest;
import java.util.Scanner;

public class q4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of triangle");
        int size = sc.nextInt();

        int progress = 0;
        for(int i = 1;i<=size;i++){
            for(int j = 1; j<= i;j++){
                progress +=1;
                System.out.print("   "+ progress);
            }
            System.out.println();
        }
    }
}