import java.util.Arrays;

public class leet910 {
    public static void main(String[] args) {
        int[] nums = {1,3,6};
        int k = 3;
        System.out.println(smallestRangeII(nums,k));

    }

    public static int smallestRangeII(int[] nums, int k) {
        if (nums.length == 0) return -1;
        Arrays.sort(nums);
        int ans = nums[nums.length-1] - nums[0];

        for(int i = 0;i< nums.length-1;i++){
            int high = Math.max(nums[i]+k,nums[nums.length-1]-k);
            int low = Math.min(nums[0]+k,nums[i+1]-k);
            ans = Math.min(ans, high-low);
        }
        return ans;
    }


}
