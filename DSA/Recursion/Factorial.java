package Recursion;
import java.util.Scanner;
public class Factorial {
    public static int fact(int n) {
        if(n==1){
            return 1;    
        }
        return n*(n-1); 
    }  
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();
        int result = fact(n);
        System.out.print(result);
        sc.close();
    }
}
