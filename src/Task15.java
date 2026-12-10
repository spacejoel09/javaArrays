import java.util.Scanner;
import java.util.Collections;
import java.util.ArrayList;

public class Task15 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> nums = new ArrayList<>();
        int a = in.nextInt();
        for (int i = 0; i < a; i++) nums.add(in.nextInt());

        ArrayList<Integer> original = new ArrayList<>(nums);

        Collections.sort(nums);

        long minDiff = Long.MAX_VALUE;
        int val1 = 0;
        int val2 = 0;

        for (int i = 0; i < a - 1; i++) {
            long diff = (long) nums.get(i + 1) - nums.get(i);
            if (diff < minDiff) {
                minDiff = diff;
                val1 = nums.get(i);
                val2 = nums.get(i + 1);
            }
        }

        int index1 = original.indexOf(val1) + 1;
        int index2 = original.indexOf(val2) + 1;

        System.out.println(minDiff);
        System.out.println(index1 + " " + index2);
    }
}
