package geminiquestions.basictooops;

import java.util.Arrays;

public class
q5 {
    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 4, 2, 7, 6, 3, 7, 3, 6, 3};
        int k = 5;
        int n = arr.length;

        k = k % n;

        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);

        System.out.println(Arrays.toString(arr));
    }

    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}