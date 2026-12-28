package arrays.quest;

public class q5 {
    public static void main(String[] args) {
        int[] arr = {2,3,0,2,4,0,4,2};

        int insertp =0;
        for(int i =0;i<arr.length;i++){
            if(arr[i]!=0){
                int temp = arr[insertp];
                arr[insertp] = arr[i];
                arr[i] = temp;
                insertp +=1;
            }else{
                continue;
            }
        }

        for(int i: arr){
            System.out.println(i);
        }

    }
}
