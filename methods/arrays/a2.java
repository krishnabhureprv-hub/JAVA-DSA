package methods.arrays;

public class a2 {
    public static void main(String[] args) {
        int arr[] = {23,12,45,3,4,6,4,3};
        arrSum(arr);
    }

    static void arrSum(int arr[]){
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }
        System.out.println(sum);
    }
}
