package arrays;
public class a1{
    public static void main(String[] args){
        int arr[];
        arr = new int[10];

        int marks[] = {100,60,70,80,60,40,30,60,70};
        for(int i =0;i<marks.length;i++){
            System.out.println(marks[i]);
        }
        for (int i : marks) {
            System.out.println(i);
        }
    }
}