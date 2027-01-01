package String;
public class s10{
    public static void main(String[] args) {
        int num = 50;
        isPrime(num);
    }

    static void isPrime(int num){
        for(int i =2;i*i<=num;i++){
            if(num%i == 0){
                System.out.println("not prime");
            }else{
                System.out.println("prime digit");
            }
        }
    }
}