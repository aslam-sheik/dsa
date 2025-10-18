
import java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
        System.out.println("enter the three digit no:");
       Scanner inp = new Scanner(System.in);
       int n = inp.nextInt();
       isboolean(n);
    }
    static boolean isboolean(int n){
        int org = n;
        int sum = 0;
       while(n>0) {
           int rem = n%10;
           n = n/10;
           sum +=rem*rem*rem;

       }
       return sum == n;
    }
}
