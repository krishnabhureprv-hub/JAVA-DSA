//holllow rectangle
package loops.quest;
import java.util.Scanner;

public class q8{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of hollow rectangle.");
        System.out.println("Enter the size of rows: ");
        int r = sc.nextInt();

        System.out.println("Enter the size of columns: ");
        int c = sc.nextInt();

        sc.close();

        for(int i = 1;i<=r;i++){
            for(int j=1;j<=c;j++){
                if(i==1 || j==1 || i == r || j ==c){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}