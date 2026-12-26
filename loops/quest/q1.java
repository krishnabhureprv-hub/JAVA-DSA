//multiplication tables of n numbers
package loops.quest;
import java.util.Scanner;
public class q1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to print the multiplication table : ");
        int num = sc.nextInt();

        for(int i = 1;i<=num;i++){
            for(int j =1; j <=10; j++){
                int res = i *j;
                System.out.println(i + " * " + j+ " = "+ res);
            }
            System.out.println();
        }
        sc.close();
    }
}
