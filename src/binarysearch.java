public class binarysearch {
    public static void main(String[]args){
        int[] arr ={1,2,5,9,8,47,56,214};
        int  target = 2;
        int ans = binarys(arr,target);
        System.out.println(ans);
    }

    static int binarys(int[] arr, int target) {
       int start = 0 ;
       int end = arr.length -1 ;
       while(start <= end){
       int mid = start +(end - start)/2;
       if (arr[mid] < target){
           start = mid + 1;
       }else if(arr[mid] > target){
           end = mid - 1;
       }else {
           return mid;
       }}
       return -1;
    }
}
