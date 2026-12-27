package methods.practice;

public class p7 {
    public static void main(String[] args) {
        findExpo(29, 03);
    }
    static void findExpo(int num, int expo){
        int calc = 1;
        for(int i =1; i<=expo;i++){
            calc *=num;
        }
        System.out.println(calc);
    }
}
