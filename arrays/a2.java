package arrays;
public class a2 {

    public static void main(String[] args){
        int arr[] = {34,23,56,57,53};

        int sum = 0;
        for(int i:arr){
            sum+=i;
        }
        System.out.println(sum);

        int mult = 1;
        for(int i:arr){
            mult *= i;
        }
        System.out.println(mult);

        int max =arr[0];
        for(int i:arr){
            if(max < i){
                max = i;
            }else{
                continue;
            }
        }
        System.out.println("max: "+ max);

        int min =arr[0];
        for(int i:arr){
            if(min > i){
                min = i;
            }else{
                continue;
            }
        }
        System.out.println("min: "+ min);
    }
}