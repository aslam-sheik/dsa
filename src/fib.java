import  java.util.Scanner;
public class fib {
    public static void main(String[] args){
        Scanner inp=new Scanner(System.in);
        System.out.println("enter the  n value:");
        int n = inp.nextInt();
        int a = 0, b = 1;
        for(int i = 0;i<n;i++){
            System.out.println(a+"");
            long next = a+b;
            a=b;
            b=(int)next;
        }





    }
}
