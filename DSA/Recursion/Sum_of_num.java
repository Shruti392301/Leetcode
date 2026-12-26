package Recursion;
import java.util.Scanner;
public class Sum_of_num {
    public static void sum(int i, int n, int sum){
        if(i==n){
            sum += i;
            System.out.print(sum);
            return;
        }
     
        sum += i;
        sum(i+1, n, sum);  
    }  
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        sum(1, 5, 0);
        sc.close();

    }
}
