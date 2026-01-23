package recurssion;

import java.util.ArrayList;

public class LinearRecurssion {
    public static void main(String[] args) {
        int[] arr ={1,2,3,4,5,6,7,8,9,3,15};
        int target = 3;
        find1(arr,target);
        System.out.println(list);
        System.out.println(find(arr,target));

    }
    static int find(int[] arr,int target){
        if(arr.length == 0) return -1;
        return helper(arr,target,0);
    }
    static int helper(int[] arr,int target,int index){
        if(index == arr.length) return -1;
        if (target == arr[index]) return index;
        return helper(arr, target, index + 1);
    }
    static void find1(int[] arr,int target){
        if(arr.length == 0) return;
        helper1(arr,target,0);
    }
    static ArrayList<Integer> list = new ArrayList<>();
    static void helper1(int[] arr,int target,int index){
        if(index == arr.length) return ;
        if (target == arr[index]) list.add(index);
        helper1(arr, target, index + 1);
    }
}
