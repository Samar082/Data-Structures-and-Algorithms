import java.util.Scanner;
public class level_01{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        if((number & 1) == 0) System.out.println("Even");
        if((number & 1) == 1) System.out.println("Odd");

        sc.close();
    }
}