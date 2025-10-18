public class linear {
    public static void main(String[] args) {
        int[] arr = {12,24,45,67,89,1,2,4,5,8,2,9,7,5,11,56};
        int element = 67;
        int ans=linearsearch(arr,element);
        System.out.println(ans);
    }


    static  int linearsearch(int[] arr,int target){
        if(arr.length==0) {
            return -1;
        }


            for(int i = 0;i< arr.length;i++) {
                int element = arr[i];
                if (target == element)
                    return i;
            }
            return -1;

    }
}
