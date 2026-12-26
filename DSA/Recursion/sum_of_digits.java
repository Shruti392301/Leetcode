package Recursion;

public class sum_of_digits {
    public static void sum(int n, int s){
        if(n==0){
            System.out.print(s);
            return;
        }
        int digit = n%10;
        s = s + digit;
        sum(n/10,s);
    }
    public static void main(String args[]){
        int n = 24674;
        sum(n,0);
    }
}
