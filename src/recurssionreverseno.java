public class recurssionreverseno {
    public static void main(String[] args) {
        System.out.println( rev(4581));;
    }
//    static int reverse(int n){
//        if(n == 0){
//            return 0;
//        }
//        int rem = n%10;
//        System.out.print(rem);
//        return reverse(n/10);
//
//    }

    public static int rev(int n){
        int digit = (int)(Math.log10(n)) + 1;
        return helper(n,digit);
    }

    private static int helper(int n,int digit) {
        if (n%10 == n) return n;
        int rem = n%10;
        return rem * (int)(Math.pow(10, digit-1)) + helper(n/10,digit-1);
    }
}
