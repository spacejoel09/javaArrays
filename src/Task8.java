import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;
public class Task8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> num = new ArrayList<>();
        int a = in.nextInt();
        for(int i=0;i <a;i++){
            num.add(in.nextInt());
        }
        int min = Collections.min(num);
        int orMin = min / 2;

        for(int i =0;i<a;i++){
            System.out.print(num.get(i) - orMin + " ");
        }
    }
}
