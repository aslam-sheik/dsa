import java.util.Scanner;
public class circle {
    public static void main(String[] args){
        Scanner imp = new Scanner(System.in);
        System.out.println("enter the radius of circle");
        double radius = imp.nextDouble();
        double pi = Math.PI;
        double result = pi*radius;
        System.out.println(result);

    }
}
