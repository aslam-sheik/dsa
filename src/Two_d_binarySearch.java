import java.util.Arrays;

public class Two_d_binarySearch {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3},
                       {6,5,4},
                       {7,8,9}};

        int target = 7;

        System.out.println(Arrays.toString(search(arr,target)));
    }

    static int[] search(int[][] arr,int target){
        int row = 0;
        int col = arr.length-1;

       while(row < arr.length && col >= 0){
           if(arr[row][col] == target){
               return new int[]{row,col};
           }

           if(arr[row][col] > target){
               col--;
           } else {
               row++;
           }



       } return new int[]{-1,-1};
    }
}
