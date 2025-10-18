public class orderagnoranceBS {
    public static void main(String[] args){
        int[] arr ={1,2,5,9,8,47,56,214};
        int  target = 2;
        int ans = ordags(arr,target);
        System.out.println(ans);
    }

    static int ordags(int[] arr, int target) {
        int start = 0 ;
        int end = arr.length - 1;
        boolean asc = arr[start]< arr[end];
        while(start <= end){
            int mid = start + (end - start)/2;
            if (arr[mid]==target){
                return mid;
            }
            if (asc){
            if(arr[mid]>target){
                end = mid - 1;
            }else
            {
                start = mid + 1;
            }
            }else {
                if (arr[mid]<target){
                    end = mid -1;
                }else {
                    start = mid + 1;
                }
            }


        }return -1;
    }
}
