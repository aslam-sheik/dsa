

public class armstrong {
    public static void main(String[] args) {


       isboolean(153);
    }
    static boolean isboolean(int n){
        int org = n;
        int sum = 0;
       while(n>0) {
           int rem = n%10;
           n = n/10;
           sum =sum+rem*rem*rem;

       }
       return sum == n;
    }
}
