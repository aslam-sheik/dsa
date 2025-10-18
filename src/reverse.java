import java.util.Scanner;
public class reverse {
    public static void main(String[]args){
        Scanner inp = new Scanner(System.in);
        System.out.println("enert the wors:");
        String name = inp.nextLine();
        for(int i = name.length()-1; i>=0; i--){
            System.out.print(name.charAt(i));
        }

    }
}
