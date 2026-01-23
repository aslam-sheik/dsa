package recurssion;

public class removeAsubsetString {
    public static void main(String[] args) {
     String ans = "abbada";
     String a ="aslamAPPlEarbina";
        System.out.println(skipApple("",a));
     System.out.println(skip("",ans));
    }
    static String skip(String p,String up){
        if(up.isEmpty()) return p;
        char ch = up.charAt(0);
        if(ch !='a'){
            return skip(p+ch,up.substring(1));
        }
        return skip(p,up.substring(1));
    }
    static String skipApple(String p,String up){
        up = up.toLowerCase();
        if(up.isEmpty()) return p;
        if(up.startsWith("app") && !up.startsWith("apple") ){
            return skipApple(p,up.substring(3));
        }
        return skipApple(p+up.charAt(0),up.substring(1));
    }
}
