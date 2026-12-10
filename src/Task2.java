import java.util.ArrayList;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        ArrayList<String> words = new ArrayList<>();
        int sm = 0;
        for(int i =0;i<a;i++){
            String an = in.next();
            words.add(an);
            if(an.charAt(0) == 'A')sm++;

        }
        System.out.println(sm);

    }
}

