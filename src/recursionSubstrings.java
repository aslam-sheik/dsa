public class recursionSubstrings {
    public static void main(String[] args) {
        String word = "aslam sheik arbina" ;
        System.out.println(skip(word));




    }

    public static String skip(String word){
        if(word.isEmpty()) {
            return "";
        }
        char ch = word.charAt(0);

        if (ch == 'a') {
            return skip(word.substring(1));
        } else {
            return ch + skip(word.substring(1));
        }

    }

    static String skip1(String set){
        String get = set.toLowerCase();
        if(get.isEmpty()) return "";
        if(get.startsWith("app") && !get.startsWith("apple")){
            return " "+skip(get.substring(3));
        } else {
            return get.charAt(0)+skip(get.substring(1));
        }
    }
}
