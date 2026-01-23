package recurssion;

public class findSortorNot {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        System.out.println(find(arr,0));

    }
    static boolean find(int[] arr,int index){
    if(index == arr.length-1) return true;
    if(arr[index]<arr[index+1]){
        return find(arr,index+1);
    }
    return false;
    }
}
