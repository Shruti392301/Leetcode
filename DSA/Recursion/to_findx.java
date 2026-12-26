package Recursion;

public class to_findx {
    public static int find(int x, int n){
        if(n==0){
            return 1;
        }
        else if(x==0){
            return 0;
        }
        
        return x*find(x,n-1);
    }
    public static void main(String args[]){
        int x=2;
        int n=3;
        int result = find(x, n);
        System.out.print(result);
    }
}
