package String;
public class s9{
    public static void main(String[] args) {
        int num = 324823857;
        printOdd(num);

    }

    static void printOdd(int num){
        while (num>0) {
            if((num%10)%2 != 0){
                System.out.println(num%10);
            }
            num = num/10;
        }
    }
}