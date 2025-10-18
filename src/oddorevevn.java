import java.util.Scanner;

class oddoreven{
    public static void main(String[] args) {
      Scanner input=new Scanner(System.in);
        System.out.println("enter the number:");
      int a = input.nextInt();
      int n = 2;
      if (a%n==0){
          System.out.println("the given number is even");
      }else
      {
          System.out.println("the given number is odd");
      }
    }
}