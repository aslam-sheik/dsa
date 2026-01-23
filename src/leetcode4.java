import java.util.Arrays;

public class leetcode4 {
    public static void main(String[] args) {
        int[] arr = {1,2};
        int[] arr2 = {3,4};
        System.out.println(findMedianSortedArrays(arr,arr2));
    }


    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        double ans = 0.0;
        int[] c = new int[nums1.length+nums2.length];
        for(int i = 0;i<nums1.length;i++){
            c[i] = nums1[i];
        }
        for(int j = 0;j<nums2.length;j++){
            c[nums1.length+j] = nums2[j];
        }

        Arrays.sort(c);

        if(c.length == 0) return -1.0;

        int s = 0;
        int end = c.length;
        int mid = s+(end-s)/2;


        if(c.length%2 == 0) {
            ans = c[mid]+c[mid-1];
            ans = ans/2;
        }

        if(c.length%2!=0) return c[mid];
        return ans;

    }
}
