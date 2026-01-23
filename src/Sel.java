import java.util.Arrays;

public  class Sel{
    public static void main(String[] args) {
        int[] num={5,89,56,12,58,96,55,55};
        sort(num);
        System.out.println(Arrays.toString(num));
    }
    static void sort(int[] arr){
        int n = arr.length;

        for(int i = 0;i<n-1;i++){
            int minvalue = i;
            for (int j = i+1; j < n; j++) {
                if(arr[j]<arr[minvalue]){
                  minvalue = j;
                }
            } int temp = arr[i];
              arr[i] = arr[minvalue];
              arr[minvalue] = temp;
        }
    }
}