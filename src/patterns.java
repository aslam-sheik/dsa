public class patterns {
     public static void main(String[] args) {


     }
     static void pattern1(int n){
          for(int i = 1;i<=n;i++){
               for(int j = 1;j<=i;j++){
                    System.out.print("* ");
               }
               System.out.println();
          }
     }

     static void pattern2(int n){
          for(int i = 1;i<=n;i++){
               for(int j = 1;j<=n;j++){
                    System.out.print("* ");
               }
               System.out.println();
          }
     }

     static void pattern3(int n){
          for(int i = 1;i<=n;i++){
               for(int j = 1;j<=n-i+1;j++){
                    System.out.print("* ");
               }
               System.out.println();
          }
     }

     static void pattern4(int n){
          for(int i = 1;i<=n;i++){
               for(int j = 1;j<=i;j++){
                    System.out.print(j+" ");
               }
               System.out.println();
          }
     }

     static void pattern5(int n){
          for(int i = 1;i<2*n;i++){
               int col = i > n ? 2*n-i:i;
               for(int j = 1;j<=col;j++){
                    System.out.print("* ");
               }
               System.out.println();
          }
     }

     static void zoho(String s){
          int n = s.length();

          for (int i = 0; i < n; i++) {
               for (int j = 0; j < n; j++) {
                    if(i == j){
                         System.out.print(s.charAt(i));
                    } else if(i+j == n-1){
                         System.out.print(s.charAt(n-1-i));
                    } else {
                         System.out.print(" ");
                    }

               }
               System.out.println("");

          }
     }




}
