package methods;
public class m1{
    public static void main(String[] args){

        for (String arg : args) {
            System.out.println(arg);
        }

        callMyName("krishna1");
    }

    public static void callMyName(){
        System.out.println("krishna");
    }
    public static void callMyName(String name){
        System.out.println(name);
    }

    
}