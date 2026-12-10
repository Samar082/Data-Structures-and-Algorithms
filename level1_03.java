import java.util.Scanner;
public class level1_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = sc.nextInt();
        int original = number;
        int rev = 0;
        while(number>0){
          int rem = number%10;
          rev = rev*10+rem;
          number = number/10;
        }
        if(original == rev) System.out.println("Palindrome");
        else System.out.println("Not Palindrome");
        sc.close();
    }
    
}
