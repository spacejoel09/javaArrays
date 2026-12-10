import java.util.Scanner;
import java.util.ArrayList;

public class Task10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> words = new ArrayList<>();
        int a = in.nextInt();
        for(int i = 0;i <a; i++) {
            words.add(in.next());
            if(words.get(i).length() == 3){
                continue;
            }
            System.out.print(words.get(i) + " ");
        }

    }
}
