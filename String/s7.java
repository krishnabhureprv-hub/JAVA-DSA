package String;

public class s7{
    public static void main(String[] args) {
        String str = "noon";
        checkPal(str);
    }

    static void checkPal(String str){
        int n = str.length();
        String new1 = "";

        for(int i = n-1;i>=0;i--){
            char ch = str.charAt(i);
            new1 = new1 + ch;
        }

        if(str.equalsIgnoreCase(new1)){
            System.out.println("palindrome");
        }else{
            System.out.println("not palindrome");
        }
    }
}