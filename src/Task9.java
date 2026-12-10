import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;
public class Task9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> num = new ArrayList<>();
        for(int i = 0;i <num.size() + 1; i++){
            num.add(in.nextInt());
            if(num.get(i) == 0){
                break;
            }
        }
        for(int i =num.size() -1;i>=0;i--){
            if(num.get(i) <= 0){
                num.remove(i);
            }
        }
        Collections.reverse(num);
        for(int i =0;i<num.size() ;i++){
            System.out.print(num.get(i) + " ");
        }
    }
}
