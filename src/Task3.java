import java.util.Scanner;
import java.util.ArrayList;
public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        ArrayList<Integer> nums = new ArrayList<>();
        ArrayList<Integer> nums2 = new ArrayList<>();
        for(int i = 0 ;i<a;i++){
            int c = in.nextInt();
            nums.add(c);
        }
        for(int i = 0 ;i<b;i++){
            int d = in.nextInt();
            nums2.add(d);
        }
        ArrayList<Integer> res = new ArrayList<>();
        res.addAll(nums);
        res.addAll(nums2);
        for(int i=0;i<res.size() ;i++){
            System.out.print(res.get(i) + " ");
        }

    }
}
