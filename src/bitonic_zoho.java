public class bitonic_zoho {
    public static int bitonic(int[] arr){
        int start = 0;
        int end = arr.length;
        while(start<=end){
            int mid = start +(end - start)/2;
            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1] ) return arr[mid];

            if(arr[mid]<arr[mid-1]){
                end = mid-1;
            }else {
                start = mid + 1;
            }
        }return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1,5,8,10,1};
        System.out.println(bitonic(arr));
    }
}
