package recurssion;

public class RotateBSRecurssion {
    public static void main(String[] args) {
     int[] arr = {5,6,7,8,9,1,2,3};
     int target = 1;
        System.out.println(find(arr,target,0,arr.length-1));
    }
    static int find(int[] arr,int target,int s,int e){
        if(s>e){
            return -1;
        }
        int mid = s+(e-s)/2;
        if (arr[mid] == target) {
            return mid;
        }

        if(arr[s]<=arr[mid]){
            if(target <= arr[mid] && target >= arr[s]){
                return find(arr,target,s,mid-1);
            }
            return find(arr,target,mid+1,e);
        }
        if(arr[s] <= target && arr[e] >= target){
            return find(arr,target,mid+1,e);
        }
        return find(arr,target,s,mid-1);
    }
}
