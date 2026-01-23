package recurssion;

public class sumofDigit {
    public static void main(String[] args) {
        System.out.println(sum(505));
    }
    static int sum(int n){
        if(n%10 == n){
            return n;
        }
        int rem = n%10;
     return rem * sum(n/10);
    }
}
