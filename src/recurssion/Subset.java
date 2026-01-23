package recurssion;

import java.util.ArrayList;

public class Subset {
    public static void main(String[] args) {
     set("","abc");
     ArrayList<String> list = setList("","abc");
        System.out.println(list);
    }
    static void set(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return ;
        }
        char ch = up.charAt(0);
        set(p+ch,up.substring(1));
        set(p,up.substring(1));
    }
    static ArrayList<String> setList(String p,String up){
        if(up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        ArrayList<String> left = setList(p+ch,up.substring(1));
        ArrayList<String> right = setList(p,up.substring(1));

        left.addAll(right);
        return left;
    }
}
