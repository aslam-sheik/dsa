import java.util.Arrays;

public  class Sel{
    public static void main(String[] args) {
        int[] num={5,89,56,12,58,96,55,55};
        System.out.println(Arrays.toString(sort(num)));
    }
    public static int[] sort(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {

            for(int j = i+1;j<=n-1;j++){
                if(arr[j]<arr[i]){
                    int temp = arr[i];
                    arr[i]= arr[j];
                    arr[j]=temp;
                }
            }
        }return arr;
    }
}