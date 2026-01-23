import java.util.Arrays;

public class cyclicsort {
    public static void main(String[] args) {
        int[] arr = {8,6,5,4,2,1,3,7,9};
        sort(arr);
        System.out.println(Arrays.toString(arr));

    }

    static  void sort(int[] arr){
        int i = 0;

        while (i<arr.length){
            int corect = arr[i]-1 ;
            if(arr[i] != arr[corect]){
               swap(arr,i,corect);
            } else{
                i++;
            }
        }
    }

    static int[] swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;

        return arr;
    }
}
