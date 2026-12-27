package methods.practice;

public class p6 {
    public static void main(String[] args) {
        findAbsulolute(-37);
    }

    static void findAbsulolute(int n){
        int abs;
        if(n < 0){
            abs = -n;
        }else{
            abs = n;
        }
        System.out.println(abs);
    }
}
