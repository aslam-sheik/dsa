import java.util.ArrayList;

public class recurssionPermutation {
    public static void main(String[] args) {
        String str = "abc";
//        ArrayList<String> ans = prmuList("",str);
//        System.out.println(ans);
        prmu("", str);

    }

    static void prmu(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        for (int i = 0; i <= p.length(); i++) {
           String s = p.substring(0,i);
           String l = p.substring(i,p.length());
           prmu(s+ch+l, up.substring(1));
        }
    }
    static ArrayList<String> prmuList(String p, String up){

        if(up.isEmpty()){
            ArrayList<String> list= new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> ans = new ArrayList<>();
        for (int i = 0; i <= p.length(); i++) {
            String s = p.substring(0,i);
            String l = p.substring(i,p.length());
            ans.addAll(prmuList(s+ch+l, up.substring(1)));
        }
        return ans;
    }
}
