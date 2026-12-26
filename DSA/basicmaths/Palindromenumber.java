import java.util.Scanner;

class Palindromenumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        int original = n;
        int rev = 0;
        while(n!=0){
            int digit = n%10;
            rev = rev*10 + digit;
            n = n/10;
        }
        if(original==rev)
            System.out.print("Number is a palindrome");
        else
            System.out.print("Number is not a palindrome");
        sc.close();
    }    
}