public class UniqueNo {
    public static void main(String[] args) {
        int[] arr = {1,2,1,6,5,8,99,99,8,5,6};
        findUnique(arr);
    }

    public static void findUnique(int[] arr) {
        int unique = 0;
        for(int n : arr) unique ^= n;
        System.out.println(unique);
    }
}
