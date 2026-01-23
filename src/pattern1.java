public class pattern1 {
    public static void main(String[] args) {
        pattern02(5);
    }

    static void pattern02(int n){
        for (int row = 0; row < 2 * n; row++) {
            int totalcoloumn = row > n ? 2*n  - row : row;
            int noOfSpaces = n - totalcoloumn;
            for (int s = 0; s < noOfSpaces; s++) {
                System.out.print(" ");
            }
            for (int coloumn = 0;coloumn < totalcoloumn; coloumn++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern01(int n){
        for (int row = 1; row <= n*2; row++) {
            int totalcoloumn = row > n ? 2*n  - row : row;
            for (int coloumn = 1; coloumn <= totalcoloumn; coloumn++) {
                System.out.print( coloumn+" ");
            }
            System.out.println();
        }
    }
}
