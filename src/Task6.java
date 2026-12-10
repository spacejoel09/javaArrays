import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;
public class Task6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> nums = new ArrayList<>();
        int a = in.nextInt();
        for(int i = 0; i<a;i++){
            int b = in.nextInt();
            nums.add(b);
        }
        Collections.reverse(nums);
        for(int i =0;i<a;i++){
            System.out.print(nums.get(i) + " ");
        }
    }
}
