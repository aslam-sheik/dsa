import java.lang.reflect.Array;
import java.util.Arrays;

public class kthmiss {
    public static void main(String[] args) {
        int[] x = {2,3,4,5,8,9};
        int target = 3;
        System.out.println(kth(x,target));

    }

    public static int kth(int[] n, int target){
        int num = 0;
        for(int i = 0;i<n.length;i++) {
             num = 0;
            for (int j : n) {
                if (i != j) {
                    num = i;
                }
            }

        }
        int k = 0;
        for( k = 0; k <=target;k++) {
            System.out.println(k);
        }return num;



    }
}
