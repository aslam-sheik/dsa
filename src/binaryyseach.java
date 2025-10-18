

public class binaryyseach {
    public static void main(String[] args) {


        int[] arr = {2, 3, 4, 6, 9, 8, 15, 26, 32};
        int target = 14;
        System.out.println(find(arr,target));
    }

    static int find(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }return start;
    }

}

