package recurssion;

import java.util.ArrayList;
import java.util.List;

public class ReturnListRecurssion {
    public static void main(String[] args) {
        int[] arr = {1,2,4,5,7,8,9,6,3,5,5};
        int target = 5;
        System.out.println(find(arr,target,0));
    }
    static List<Integer> find (int[] arr,int target,int index){
        List<Integer> ans = new ArrayList<>();
        if(arr.length == 0) return ans;
        if(index == arr.length) return ans;
        if(target == arr[index]){
            ans.add(index);
        }
        List<Integer> belowAns =  find(arr,target,index+1);
        ans.addAll(belowAns);
        return ans;
    }
}
