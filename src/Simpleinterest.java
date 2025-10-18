import java.util.Scanner;
public class Simpleinterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the principle amount:");
        int p = input.nextInt();
        System.out.println("enter the no of time:");
        int n = input.nextInt();
        System.out.println("enter the rate:");
        int r = input.nextInt();

        int SI = p*n*r/100;
        System.out.println(SI);

    }
}
