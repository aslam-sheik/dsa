package recurssion;
import java.util.ArrayList;
public class ReturnArrayListRecurssion {
    public static void main(String[] args) {
     int[] arr = {1,2,3,9,4,5,6,7,8,9,9};
     int target = 9;
     ArrayList<Integer> ans= new ArrayList<>();
     find(arr,target,0,ans);
        System.out.println(ans);
    }
    static ArrayList<Integer> find(int[] arr,int target,int index,ArrayList<Integer> ans) {
        if(arr.length == 0) return ans;
        if (index == arr.length) return ans;
        if(arr[index] == target){
            ans.add(index);
        }
            return  find(arr,target,index+1,ans);
    }
}
