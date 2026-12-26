//inverted half pyramid with numbers
package loops.quest;
import java.util.Scanner;

public class q10{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size: ");
        int size = sc.nextInt();
        sc.close();

        for(int i=size;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}