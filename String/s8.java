package String;

public class s8{
    public static void main(String[] args) {
        int num = 3424243;
        printNum(num);
    }

    static void printNum(int num){
        while(num >0){
            System.out.println(num%10);
            num = num/10;
        }
    }
}