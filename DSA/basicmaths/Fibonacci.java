import java.util.Scanner;

class Fibonacci{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int first = 0;
        int second = 1;
        int next;
        for(int i=1; i<=n; i++){
            System.out.print(first);
            
            next = first + second;
            first = second;
            second = next;
        }sc.close();
    }    
}