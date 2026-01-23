import java.util.Arrays;

public class Insertion {

    public static void main(String[] args) {
        int[] arr = {8,6,5,4,2,1,3,7,9};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }
    
    
    static void sort(int[] arr){
        if(arr.length == 0) return;

        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j > 0;j--) {
                if (arr[j - 1]>arr[j]){
                    swap(arr,j,j-1);
                } else{
                    break;
                }
            }
            
        }
    }

    static int[] swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        return arr;
    }
}
