import java.util.Arrays;

public class findTarget {
    public static void main(String[] args) {
        int[][] arr={{1,5,8,10},
                     {5,6,9},
                     {8,4,7}};
        int target = 10;
        System.out.println(Arrays.toString(findno(arr,target)));
    }
    static int[] findno(int[][] arr, int tar){
        if (arr.length == 0) return new int[]{-1,-1};
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if(arr[i][j] == tar) return new int[]{i,j};

            }

        }return new int[]{-1,-1};
    }
}
