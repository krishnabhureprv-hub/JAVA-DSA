package arrays.quest;

public class q6 {
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,3},
            {4,1,5},
            {6,3,7}
        };
        int matrixSum = 0;
        for(int i = 0;i<arr.length;i++){
            int row = 0;
            for(int j =0;j<arr[i].length;j++){
                
                System.out.print(arr[i][j]+", ");
                row += arr[i][j];
                
                matrixSum += arr[i][j];
            }
            System.out.print("  row sum: "+row);
            System.err.println();
        }

        for(int j = 0;j<arr[0].length;j++){
            int col = 0;
            for(int i =0;i<arr.length;i++){
                col += arr[i][j];
            }
            System.out.println("sum of col "+ j+"is: "+col);
        }

        System.out.println("Matrix sum: "+matrixSum);
    }
}
