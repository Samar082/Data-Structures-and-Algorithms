import java.util.Scanner;
import java.lang.Math;

public class level1_06 {
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        
        if (isPrime(n)) {
            System.out.println("Prime...");
        } else {
            System.out.println("Not Prime...");
        }
        sc.close();
    }
}
