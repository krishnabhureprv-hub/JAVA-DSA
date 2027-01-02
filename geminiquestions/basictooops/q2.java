//second smallet and second larget in array
package geminiquestions.basictooops;

public class q2{
    public static void main(String[] args) {
        int[] arr = {2,3,1,4,6,3,34,23,43,23,32,43,67,43,23,74,42};
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        int min1 = Integer.MAX_VALUE;
        int max1 = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(max < arr[i]){
                max1 = max;
                max = arr[i];

            }

            if(min > arr[i]){
                min1 = min;
                min = arr[i];
            }
        }

        System.out.println("Min: "+min+" Max: "+max);

        System.out.println("SMax: "+max1+" SMin: "+min1);
    }

}