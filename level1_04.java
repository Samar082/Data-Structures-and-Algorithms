
import java.util.Scanner;

public class level1_04 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number = sc.nextInt();
        int org = number;
        int original = number;

        int count = 0;
        long sum = 0;

        while (number > 0) {
            count++;
            number = number / 10;
        }

        System.out.println("Number of digits: " + count);

        while (original > 0) {
            int rem = original % 10;
            sum = sum + (long)Math.pow(rem, count);
            original = original / 10;
        }

        if (sum == org)
            System.out.println("Armstrong");
        else
            System.out.println("Not Armstrong");

        sc.close();
    }
}
