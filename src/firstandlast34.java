public class firstandlast34 {
    public static int[] searchRange(int[] nums, int target){
        int[] arr = {-1,-1};

        arr[0] = search(nums,target,true);
        if(arr[0] != -1){
            arr[1] = search(nums,target,false);
        }return arr;
    }


    public static int search(int[] nums,int target,boolean ex){
        int ans = -1;
        int start = 0;
        int end = nums.length-1;

        while(start<=end){
            int mid = start + (end - start)/2;


            if(nums[mid] > target) {
                end = mid - 1;
            }
            else if(nums[mid] < target){
                start = mid +1;
            } else{
                ans = mid;
                if(ex) {
                    end = mid - 1;
                }
                    else{
                        start = mid +1;
                    }

            }
        } return ans;
    }
}
