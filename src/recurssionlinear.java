public class recurssionlinear {
    public static void main(String[] args) {
        int[] arr = {1,1,25,85,9,6,44,52,77,85,21,123};
        System.out.println(findindex(arr,85, arr.length-1));
    }



    public static int findindex(int[] arr,int target,int index){
        if(index == -1){
            return -1;
        }


        if(arr[index] == target){
            return index;
        }
        return findindex(arr,target,index-1);
    }
}
