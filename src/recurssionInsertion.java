import java.util.Arrays;

public class recurssionInsertion {
    public static void main(String[] args) {
        int[] arr = {8,6,5,4,2,1,3,7,9};
        Insertion(arr,0);
        System.out.println(Arrays.toString(arr));

    }

    static void Insertion(int[] arr,int n){
        if(arr.length == 0) return ;

        if(n == arr.length) return;

        int i = n;

        while(i>0 && arr[i-1]>arr[i]){
            swap(arr,i,i-1);
            i--;
        }





        Insertion(arr, n+1);

    }
    static int[] swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;

        return arr;
    }
}
