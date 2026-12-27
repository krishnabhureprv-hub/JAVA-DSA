package arrays.multidarray;
import java.util.Scanner;

public class m1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int arr[][] = new int[a][b];
        for(int i =0;i<a;i++){
            for(int j = 0;j<b;j++){
                System.out.println("Enter value at "+ i + ", "+j +" : ");
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i = 0;i<a;i++){
            for(int j = 0;j<b;j++){
                System.out.println(" value at "+i+", "+j+" :"+ arr[i][j]);
            }
        }
    }
}