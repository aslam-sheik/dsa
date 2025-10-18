import java.util.Scanner;
public class greeting {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        System.out.println("enter the name:");
        String name;
        name = input.nextLine();
        System.out.println("welcome  "+ name);
    }
}
