import java.util.Scanner;

class poweroftwo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        while(n%2==0 && n>0){
            n=n/2;
        }
        if(n==2){
            System.out.print("Is a power of two");
        }else{
            System.out.print("Not a power of two");
        }
        sc.close();
    }    
}