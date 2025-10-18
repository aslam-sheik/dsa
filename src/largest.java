import java.util.Scanner;
public class largest {
    public static void main(String args[]){
        Scanner inp=new Scanner(System.in);
        System.out.println("enter two values;");
        int a = inp.nextInt();
        int b = inp.nextInt();
        if (a>b){
            System.out.println("a is largest no");
        }else {
            System.out.println("b is a largest no");
        }

    }
}
