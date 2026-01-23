import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        String samp = inp.nextLine();
        System.out.println(ispalindrome(samp));
    }

    public static boolean ispalindrome(String samp) {
        String cleaned = samp.toLowerCase().replaceAll("[^a-z]", "");

        int left = 0;
        int right = cleaned.length() -1;
        while(left<right){
            if(cleaned.charAt(left) != cleaned.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}
