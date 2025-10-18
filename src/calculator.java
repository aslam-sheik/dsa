import java.util.Scanner;

class calculator{
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        int ans = 0;


        while(true){
            System.out.print("enter the  value to operate math functions");
            char op = inp.next().trim().charAt(0);
            if(op == '+' || op == '-' || op == '*' || op == '%' || op == '/') {
                System.out.print("enter two values");
                int a = inp.nextInt();
                int b = inp.nextInt();
                if (op == '+') {
                    ans = a + b;
                }
                if (op == '-') {
                    ans = a - b;
                }
                if (op == '*') {
                    ans = a * b;
                }
                if (op == '%') {
                    ans = a % b;
                }
                if (op == '/') {
                    ans = a / b;
                }
            }else if (op == 'x'){
                break;
                }
            else {
                    System.out.println("invalid input");
                }

                System.out.println(ans);


        }


    }
}