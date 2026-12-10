import java.util.Scanner;
public class level1_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int sum = 0;
        int product = 1;
        while (number>0) {
            int rem = number%10;
            sum = sum+rem;
            product = product*rem;
            number = number/10;
        }
        System.out.println(sum);
        System.out.println(product);
        sc.close();
    }
}
