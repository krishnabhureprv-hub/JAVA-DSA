package methods.arrays;

public class a3 {
    public static void main(String[] args) {
        int arr[] = {2,3,4,5,6,7,8};
        doubleArr(arr);
    }

    static void doubleArr(int arr[]){

        for(int i=0;i<arr.length; i++){
            arr[i] = arr[i]*2; 
        }
        for(int i:arr){
            System.out.println(i);
        }
    }
}
