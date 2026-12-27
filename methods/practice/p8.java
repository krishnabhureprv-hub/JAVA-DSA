package methods.practice;
import java.util.Random;

public class p8 {
    private static final Random rand = new Random();
    public static void main(String[] args) {
        printRandom(39);
    }

    static void printRandom(int n){
        int random = rand.nextInt(1, n);
        System.out.println(random);
    }
}
