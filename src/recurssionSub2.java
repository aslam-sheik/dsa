import java.util.ArrayList;
import java.util.List;

public class recurssionSub2 {
    public static void main(String[] args) {
//        int[] arr = {1,2,3};
//        List<List<Integer>> ans = exam(arr);
//        for (List<Integer> list : ans){
//            System.out.print(list);
//        }
        String ans = "abc";
        subSeq("",ans);

    }
    static void subSeq(String p,String up){
        if(up.isEmpty()){
            System.out.print("["+p+"]");
            return;
        }

        char ch  = up.charAt(0);
        subSeq(p+ch,up.substring(1));
        subSeq(p,up.substring(1));
    }

    static ArrayList<String> subSeqRet(String p, String up){
        if(up.isEmpty()){
           ArrayList<String> ans = new ArrayList<>();
           ans.add(p);
            return ans;
        }

        char ch  = up.charAt(0);
        ArrayList<String> left = subSeqRet(p+ch,up.substring(1));
        ArrayList<String> right = subSeqRet(p,up.substring(1));

        left.addAll(right);
        return left;
    }

    static List<List<Integer>> exam(int[] arr){
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num : arr){
            int n = outer.size();
            for (int i = 0; i < n; i++) {
                List<Integer> inner = new ArrayList<>(outer.get(i));
                inner.add(num);
                outer.add(inner);
            }
        }
        return outer;
    }

}
