package loops.quest;
public class q12{
    public static void main(String[] args){
        int n = 5;
        int total = 0;
        for(int i=1;i<=n;i++){
            for(int j =1;j<=i;j++){
                total += 1;
                System.out.print(total+"   ");
            }
            System.out.println();
        }
    }
}