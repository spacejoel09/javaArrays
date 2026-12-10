import java.util.Scanner;
import java.util.ArrayList;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        double sm = 0;
        int cn = 0;
        for(int i = 0;i<a;i++){
            double d = in.nextDouble();
            if(d < 0){
                cn++;
                sm+= d;

            }
        }
        System.out.printf("%d %.2f" ,cn, sm);

    }
}
