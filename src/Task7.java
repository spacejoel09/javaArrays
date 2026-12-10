import java.util.Scanner;
import java.util.ArrayList;
public class Task7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        ArrayList<Integer> nums = new ArrayList<>();
        for(int i = 0;i<a;i++){
            int b = in.nextInt();
            nums.add(b);
        }
        for(int i =0;i<a;i++){
            if(nums.get(i) == nums.get(i+1)){

            }
        }
    }
}
