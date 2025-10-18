import java.util.Arrays;

public class linear2d {
    public static void main(String[] args) {
        int[][] arr = {
                {12,78,45},
                {87,96,51},
                {5,5}
        };
        int target = 51;
        int[] ans = search(arr,target);
        System.out.println(Arrays.toString(ans));
        System.out.println(Arrays.toString(max(arr)));
    }

    static int[] search(int[][] arr,int target){
        if (0 == arr.length){
            return new int[]{-1,-1};
        }
        for (int i = 0;i<arr.length;i++){
            for (int j = 0; j<arr[i].length; j++){
                if(target == arr[i][j]){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }

    static int[] max(int[][] arr) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (max < arr[i][j]) {
                    max = arr[i][j];
                }
            }
        }return new int[]{max};
    }
}
