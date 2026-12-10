import java.util.Scanner;
import java.util.ArrayList;

public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        ArrayList<Integer> numbers = new ArrayList<>();
        for(int i =0;i<=a;i++){
            int num = in.nextInt();
            if(num < 0){
                num = 0;
            }
            numbers.add(num);

        }
        System.out.println(numbers);

    }

}
