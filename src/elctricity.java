import java.util.Scanner;
public class elctricity {
    public static void main(String[]args){
        Scanner inp = new Scanner(System.in);
        System.out.println("enter the unit user used:");
        int unit = inp.nextInt();
        int rate=6;
        int extrach = 100;
        int tax = 50;
        int total = unit*rate+tax+extrach;
        System.out.println("the tootal amount is:"+total);
    }
}
