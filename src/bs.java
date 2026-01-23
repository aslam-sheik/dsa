import java.util.Arrays;

public class bs {
    static int[] bseach(int[][] arr,int target){
        int start = 0;
        int end = arr[0].length-1;

        while (start < arr.length && end >= 0)
        {
            if(target == arr[start][end]){
                return new int[]{start,end};
            }
            if(target<arr[start][end]){
                end--;
            }else {
                start++;
            }
        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}};
        int target = 8;
        System.out.println(Arrays.toString(bseach(arr,target)));
    }
}
