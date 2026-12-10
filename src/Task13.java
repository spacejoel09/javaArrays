import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;
public class Task13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        ArrayList<Integer> num = new ArrayList<>();
        for(int i = 0;i<a;i++){
            num.add(in.nextInt());
        }
        int d = Collections.min(num);
        num.remove(Integer.valueOf(d));
        int sec = Collections.min(num);
        num.remove(Integer.valueOf(sec));

        num.add(0,d);
        num.add(sec);
        for(int i = 0;i<a;i++) System.out.print(num.get(i) + " ");

    }
}
