//palindromatic number pyramid
package loops.quest;
import java.util.Scanner;

public class q7{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of palindromic number puyramid : ");
        int size = sc.nextInt();
        sc.close();

        for(int i = 1;i<=size;i++){
            for(int j = 1;j<=size-i;j++){
                System.out.print("  ");
            }
            for(int j = 1;j<=i;j++){
                System.out.print(j+" ");
            }

            for(int j = i-1;j>0;j--){
                System.out.print(j+" ");
            }
            System.out.println();
        }

    }
}