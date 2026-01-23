public class Findmissingofn {
    public static int finder(int[] arr){
        int n = arr.length;
        if (n == 0){
            return -1;
        }
        int total = (n+1)*(n+2)/2;
        for (int nums:arr) {
            total -=nums ;
        }return total;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        System.out.println(finder(arr));

    }
}
