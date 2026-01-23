import java.util.Arrays;

public class recursionMerge {
    public static void main(String[] args) {
        int[] arr = {8,4,6,5,2,7,1};
        arr =  Merge(arr);
        System.out.println(Arrays.toString(arr));
    }


    public static int[] Merge(int[] arr){
        if(arr.length == 1 ) return arr;

        int mid = arr.length/2;

        int[] left = Merge(Arrays.copyOfRange(arr,0,mid));
        int[] right = Merge(Arrays.copyOfRange(arr,mid,arr.length));

        return merge(left,right);
    }

    public static int[] merge(int[] first,int[] second){
        int[] sort = new int[first.length+ second.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while(i< first.length && j< second.length){
            if(first[i]<second[j]){
                sort[k] = first[i];
                i++;
            } else {
                sort[k] = second[j];
                j++;
            }
            k++;

        }

        while(i<first.length){
            sort[k] = first[i];
            i++;
            k++;
        }
        while(j<second.length){
            sort[k] = second[j];
            j++;
            k++;
        }
        return sort;
    }
}
