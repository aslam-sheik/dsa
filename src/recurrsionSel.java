import java.util.Arrays;

public class recurrsionSel {
    public static void main(String[] args) {
        int[] arr = {2,5,8,3,6,9,10};
        selectionsort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

    }

    static void selectionsort(int[] arr, int n, int e){
        if(n >= e) return;

        int minvalue = n;

        for (int i = n +1; i < arr.length; i++) {
            if (arr[minvalue] > arr[i]) {
                minvalue = i;
            }
        }
            int temp = arr[minvalue];
            arr[minvalue] = arr[n];
            arr[n] = temp;

            selectionsort(arr, n +1, e);


    }
}
