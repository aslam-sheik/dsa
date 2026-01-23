import java.util.Arrays;

public class recurssionbubble {
    public static void main(String[] args) {
     int[] arr = {5,6,4,2};
     bublerec(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    static void bublerec(int[] arr , int i, int n){
        if(n == 0)return;
     if(i<n){
        if(arr[i]>arr[i+1]){
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }
        bublerec(arr,i+1,n);
     }else {
         bublerec(arr,0,n-1);
     }
    }
}
