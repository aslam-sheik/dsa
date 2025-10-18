import java.util.Arrays;

public class celing {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        int target = 4;
        System.out.println((seiling(arr,target)));
    }

    public static int seiling(int[] arr, int target) {
        int start = 0;
        int end = arr.length -1;

        if (target > arr[end]){
            return -1;
        }

        while(start <= end ){
            int mid = start +(end - start)/2;

            if(arr[mid]==target){
                return arr[mid];
            }
            if(arr[mid] < target){
                start = mid+1;
            }else{
                end = mid-1;
            }

        }return arr[start];
    }
}
