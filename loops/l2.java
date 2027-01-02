package loops;

public class l2{
    static void main(String[] args) {
        int num = 4;
        for(int i = 1;i<=10;i++){
            if(i==5){
                //continue;
                break;
            }else{
                System.out.println(i*num);
            }

        }
    }
}