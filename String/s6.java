package String;

public class s6 {
    public static void main(String[] args) {
        String name= "krishna";

        System.out.println(reverseString(name));;

    }

    static String reverseString(String str){
        String reverse = "";
        int n = str.length();
        for(int i=n-1;i>=0;i--){
            char ch = str.charAt(i);
            reverse = reverse+ch;
        }

        return reverse;
    }
}
