import java.util.Scanner;
public class level1_07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range: ");
        int start = 1;
        int end = sc.nextInt();
        boolean[] isPrime = new boolean[end]; 
        for(int i = 0; i<end; i++){
             isPrime[i] = true;
        }
        for(int i = 1; i<=end; i++){
            if(isPrime[i]){
                 
            }
        }
        
        sc.close();
    }
}
