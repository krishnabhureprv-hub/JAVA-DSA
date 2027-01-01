package String;

public class s8{
    public static void main(String[] args) {
        int num = 3424243;
        printNum(num);
    }

    static void printNum(int num){
        int count =0;
        int sum = 0;
        while(num >0){
            System.out.println(num%10);
            sum += num%10;
            count++;
            num = num/10;
        }
        System.out.println("digit count: "+count);
        System.out.println("digit sum: "+ sum);
    }
}