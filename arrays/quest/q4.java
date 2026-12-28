package arrays.quest;

public class q4 {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,7,8,4,5};
        int min = Integer.MAX_VALUE;
        for(int i =0;i<arr.length;i++){
            if(min > arr[i]){
                min = arr[i];
            }
        }

        int min1 = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(min < arr[i] && min1 > arr[i]){
                min1 = arr[i];
            }
        }
        System.out.println("2nd min: "+ min1);
    }
}
