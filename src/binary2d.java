import java.util.Arrays;

public class binary2d {

    public static void main(String[] args) {
        int[][] arr = {{1 ,2  ,3   ,4},
                       {5 ,6  ,7   ,8},
                       {9 ,10 ,11  ,12},
                       {13,14 ,15  ,16}};
        int target = 8;
        System.out.println(Arrays.toString(bs2d(arr,target)));
    }


    static int[] bs2d(int[][] arr,int target){
        int row = arr.length;
        int col = arr[0].length;

        if(row == 1){
            return bs(arr,0,0,col-1,target);
        }
        int rs = 0;
        int re = row-1;
        int cm = col/2;

        while (rs<re-1) {
            int rmid = rs + (re - rs) / 2;
            if (arr[rmid][cm] == target) return new int[]{rmid, cm};

            if (arr[rmid][cm] < target) {
                rs = rmid;
            } else {
                re = rmid;
            }
        }

            if(arr[rs][cm] == target)return new int[]{rs,cm};
            if(arr[rs+1][cm] == target)return new int[]{rs+1,cm};

            if(target <= arr[rs][cm-1] )return bs(arr,rs,0,cm-1, target);
            if(target >= arr[rs][cm+1]&& target <= arr[rs][col-1])return bs(arr,rs,cm+1,col-1, target);

            if(target <= arr[rs+1][cm-1]){
                return bs(arr,rs+1,0,cm-1, target);
            } else {
                return bs(arr, rs + 1, cm + 1, col - 1, target);
            }


    }

     static int[] bs(int[][] arr,int rStart,int cStart,int cEnd,int target) {
        while(cStart<=cEnd){
            int mid = cStart + (cEnd-cStart)/2;
            if(arr[rStart][mid] == target) return new int[]{rStart,mid};

            if(arr[rStart][mid] < target){
                cStart = mid + 1;
            }else {
                cEnd = mid - 1;
            }
        }return new int[]{-1,-1};
    }

}