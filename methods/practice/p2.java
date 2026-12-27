package methods.practice;

public class p2 {
    public static void main(String[] args) {
        printSum(24);
    }

    static void printSum(int n){
        int sum = 0;
        for(int i = 0;i<n;i++){
            sum+=i;
        }
        System.out.println("Sum of all numbers : "+sum);
    }
}
