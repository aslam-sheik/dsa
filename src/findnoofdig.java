public class findnoofdig {
    public static void main(String[] args){
        int[] num = {12,456,7890,1125};
        System.out.println(noofdigits(num));

    }

    static int noofdigits(int[] nums){
        int count = 0;
        for (int num : nums)
        {
            if(even(num))
                count++;
        }return count;
    }

     static boolean even(int num) {
         int numofdigit = digit(num);
         if (numofdigit % 2 == 0){
             return true;
         }return false;
     }

    static int digit(int num){
        int count = 0;
        while (num>0){
            num = num /10;
            count ++;
        }return count;
    }
}
