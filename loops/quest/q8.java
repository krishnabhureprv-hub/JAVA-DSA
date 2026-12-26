//sandglass pattern
package loops.quest;
import java.util.Scanner;

public class q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int size = sc.nextInt();
        sc.close();

        for(int i = size; i>=1;i--){
            for(int j = 1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
        }
        for(int i =1;i<=size;i++){
            for(int j=1;j<=i;j++){
                System.out.print(" ");
            }
            for(int j=size-1;j>=i;j++){
                System.out.print("*");
            }
        }
    }
}