package geminiquestions.basictooops;

public class q1 {
    public static void main(String[] args) {
        int number =  34524;
        divideCount(number);
    }

    static void divideCount(int digit){
        int count = 0;
        while(digit>0){
            if(digit%(digit%10) == 0){
                count ++;
            }
            digit = digit/10;
        }
        System.out.println("count: "+count);
    }
}
