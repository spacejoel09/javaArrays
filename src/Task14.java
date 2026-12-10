import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;
public class Task14 {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);
        ArrayList<String> words = new ArrayList<>();
        int a = in.nextInt();
        for(int i =0;i<a;i++)words.add(in.next());
        Collections.sort(words);
        for(String word:words){
            System.out.print(word + " ");
        }
    }
}
