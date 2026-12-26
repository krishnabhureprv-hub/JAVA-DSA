//number square grid
package loops.quest;
import java.util.Scanner;
public class q2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N(Rows) x N(Columns) respectively ->");
        int row = sc.nextInt();
        int column = sc.nextInt();

        for(int i =1;i<=row;i++){
            for(int j =1;j<=column;j++){
                System.out.print(" "+j);
            }
            System.out.println();
        }
    }
}