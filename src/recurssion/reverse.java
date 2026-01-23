package recurssion;

public class reverse {
    public static void main(String[] args) {
        System.out.println(pali(12321));
    }
    static void reverseno(int n){
        if(n == 0){
            return ;
        }
        int rem = n%10;
        System.out.print(rem);
          reverseno(n/10);
    }
    static int sum = 0;

    static int reverseno1(int n){
        if(n == 0){
            return n ;
        }
        int rem = n%10;
        sum = sum*10+rem;

        return reverseno1(n/10);
    }

    static int revrec(int n){
        int digit = (int)(Math.log10(n))+1;
        return helper(n,digit);
    }
    static int helper(int n,int digit){
        if(n %10 == n) return n;
        int rem = n%10;
        rem = rem*(int)Math.pow(10,digit-1);
        return rem + helper(n/10,digit-1);
    }

    static boolean pali(int n){
        return n == revrec(n);
    }
}
