package String;
public class s2{
    public static void main(String[] args) {
        String name1 = "krishna";
        String name2 = "Krishna";
        String name3 = new String("krishna");

        if(name1.equalsIgnoreCase(name2)){
            System.out.println("Stirng are equal");
        }else{
            System.out.println("not equl");
        }
    }
}