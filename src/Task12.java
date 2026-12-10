import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;
public class Task12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        ArrayList<Integer> numod = new ArrayList<>();
        ArrayList<Integer> numev = new ArrayList<>();

        for(int i=0;i<a;i++){
            int v = in.nextInt();
            if(v % 2 != 0){
                numod.add(v);
            }
            if(v % 2 == 0){
                numev.add(v);
            }

        }
        Collections.sort(numev, Collections.reverseOrder());
        Collections.sort(numod);
        ArrayList<Integer> res = new ArrayList<>(numod);
        res.addAll(numev);
        for(int i =0;i < res.size()  ;i++){
            System.out.print(res.get(i) + " ");
        }



    }
}
