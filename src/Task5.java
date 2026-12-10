import java.util.ArrayList;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        ArrayList<Integer> nums = new ArrayList<>();
        for(int i = 0;i<a;i++){
            int b= in.nextInt();
            nums.add(b);

        }
        int last = nums.get(a-1);

        for(int i =a-1;i> 0 ;i--){
            nums.set(i,nums.get(i -1));
        }
        nums.set(0,last);
        for(int i = 0; i <a ;i++){
            System.out.print(nums.get(i) + " ");
        }
    }
}
