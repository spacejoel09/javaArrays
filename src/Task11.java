import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
public class Task11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> num = new ArrayList<>();
        if(in.hasNextLine()){
            String line = in.nextLine();
            Scanner ln = new Scanner(line);
            while(ln.hasNextInt()){
                num.add(ln.nextInt());
            }
            ln.close();
        }

        Collections.sort(num);


        for(int i = 0;i<num.size();i++){
            System.out.print(num.get(i) + " ");
        }
    }
}
