import java.util.*;

public class sa {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.println("enter the no of product");
        int n = inp.nextInt();
        int[] product_id = new int[n];
        int[] sales_unit = new int[n];

        for(int i = 0;i < n; i++){
            product_id[i] = inp.nextInt();
            sales_unit[i] = inp.nextInt();
        }
        int max=0;
        for(int i = 1;i<n;i++){
            if (sales_unit[i] > sales_unit[max]){
                max = i;
            }

        }
        System.out.println("highest saled product");
        System.out.println(product_id[max]+"  "+sales_unit[max]);



    }
}
