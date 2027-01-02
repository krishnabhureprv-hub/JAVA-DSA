package geminiquestions.basictooops;

public class q4 {
    public static void main(String[] args) {
        String name = "racecar";
        String check = "";
        for(int i=name.length()-1;i>=0;i--){
            check = check + name.charAt(i);
        }

        if(name.equalsIgnoreCase(check)){
            System.out.println("Palindrome");
        }else{
            System.out.println("not palindrome");
        }
    }
}
