package recurssion;

import java.util.Arrays;

public class BubbleRecurssion {
    public static void main(String[] args) {
        int[] arr = {5, 10, 1, 2, 3, 6, 4, 5, 8, 9, 10};
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void sort(int[] arr,int i,int n){
        if(n == 0)return;
        if(i<n){
            if(arr[i]>arr[i+1]){
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
            sort(arr,i+1,n);
        }else {
            sort(arr,0,n-1);
        }
    }
}
