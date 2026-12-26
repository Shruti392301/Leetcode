package Recursion;
public class primenumber {
    public static void check(int n, int i){
        if(n<=1){
            System.out.println("Not prime");
            return;
        }
        if(i*i>n){
            System.out.print("prime");
            return;
        }
        check(n,i+1);
    }
    public static void main(String args[]){
        int n=7;
        check(n,2);
    }
}
