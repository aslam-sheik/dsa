public class Nonrepeationchar {

    static Character nonrepeat(String str){
        int length = str.length();
        if(length == 0) return null;
        int[] count = new int[256];
        for (int i = 0; i < length; i++) {
            count[str.charAt(i)]++;
        }
        for (int i = 0; i < length; i++) {
            if(count[str.charAt(i)] == 1) return str.charAt(i);
        }
        return null;
    }
}
