package recurssion;

public class bsrec {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int target = 9;
        int ans = bs(arr,target,0,arr.length-1);
        System.out.println(ans);

    }
    static int bs(int[] arr,int target,int s,int e){
        if(s>e) return -1;
        int mid = s+(e-s)/2;
        if(arr[mid]==target) return mid;
        if(arr[mid]>target){
            return bs(arr,target,s,mid-1);
        } else {
            return bs(arr,target,mid+1,e);
        }
    }
}
