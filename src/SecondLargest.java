public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {1,5,6,7,8,90};
        System.out.println(secondl(arr));
    }
    public static int secondl(int[] arr){
        int n = arr.length;

        if(n == 0) return -1;
        if (n == 1) return arr[0];


        boolean same = true;
        for (int i = 1; i < n; i++) {
            if(arr[i] != arr[0]){
               same = false;
               break;
            }
        }
        if(same) return arr[0];

        int max = Integer.MIN_VALUE;
        int semax = Integer.MIN_VALUE;

        for (int num:arr) {
            if(max<num){
                semax = max;
                max = num;
            } else if (max>num && num>semax) {
                semax = num;
            }

        }return semax;
    }
}
