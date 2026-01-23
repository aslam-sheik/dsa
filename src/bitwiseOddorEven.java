
class bitwiseOddorEven {
    public static void main(String[] args) {
        int k = 1209877;
        checkore(k);
    }

    public static void checkore(int n){
        if((n & 1) == 1){
            System.out.println("is odd");
        } else {
            System.out.println("is even");
        }
    }

}