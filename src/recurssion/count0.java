package recurssion;

public class count0 {
    public static void main(String[] args) {
        System.out.println(count(120470089,0));
    }
    static int count(int n,int c){
        if(n == 0){
            return c;
        }
        if(n%10 == 0){
            c += 1;
            return count(n/10,c);
        } else {
            return count(n/10,c);
        }
    }
}
