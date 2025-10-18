import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        System.out.println("enter the word:");
        Scanner inp = new Scanner(System.in);
        String samp = inp.next();
        boolean ispalindrome = true;
        for (int i = 0; i < samp.length() / 2; i++) {
            if (samp.charAt(i) != samp.charAt(samp.length() - 1 - i)) {
                ispalindrome = false;
                break;
            }
        }
        if(ispalindrome){
            System.out.println("is it palindrome");
        } else {
            System.out.println("is not palindrome");
        }

    }
}
