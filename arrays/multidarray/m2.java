package arrays.multidarray;
import java.util.Scanner;
public class m2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of arraa muld: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int arr[][][] = new int[a][b][c];

        for(int i =0;i<a;i++){
            for(int j = 0;j<b;j++){
                for(int k = 0;k<c;k++){
                    System.out.println("Enter value at "+i+", "+j+", "+k+" : ");
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        int sum = 0;
        for(int i =0;i<a;i++){
            for(int j = 0;j<b;j++){
                for(int k = 0;k<c;k++){
                    System.out.println("value at "+i+", "+j+", "+k+" : "+ arr[i][j][k]);
                    sum +=arr[i][j][k];
                }
            }
        }
        System.out.println("sum: "+sum);
    }
}