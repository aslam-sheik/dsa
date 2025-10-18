public class asstwo {

    public static void main(String[] args) {
        int days = 0;
        int[] aug = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31};
        for (int i = 1; i < aug.length + 1; i++) {
            if (i % 2 == 0) {
                 days++;

            }

        }
        System.out.println(days);
    }

}
