package arrays.quest;

public class q2 {
    public static void main(String[] args) {
        int[][] matrix= {
            {1,2,3},
            {4,5,6}
        };

        for(int i =0;i<matrix.length;i++){
            int arrsum = 0;
            for(int j=0;j<matrix[i].length;j++){
                arrsum += matrix[i][j];
                System.out.print(matrix[i][j]);
            }
            System.out.print("   "+ arrsum);
            System.out.println();
        }
    }
}
