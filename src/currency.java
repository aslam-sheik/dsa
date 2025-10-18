import java.util.Scanner;

public class currency {
    public static void main(String[] args) {
        System.out.println("give some a,ount to conver rupees to doll;");
        Scanner inp=new Scanner(System.in);
        int a = inp.nextInt();
        a = a*82;
        System.out.println("$"+a);
    }
}
