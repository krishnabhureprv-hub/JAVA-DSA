package geminiquestions.basictooops;

import java.util.Arrays;

public class q3 {
    public static void main(String[] args) {
        int[] arr = {3,5,0,6,0,3,0};
        int pointer = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] !=0){
                int temp = arr[pointer];
                arr[pointer] = arr[i];
                arr[i] = temp;
                pointer++;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
