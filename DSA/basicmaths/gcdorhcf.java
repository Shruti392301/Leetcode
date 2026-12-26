import java.util.Scanner;

class gcdorhcf{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two number: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int gcd=0;
        for(int i=1; 1<=a && i<=b; i++){
            if(a%i==0 && b%i == 0){
                gcd = i;
            }
        }
        System.out.print(gcd);
        sc.close();
    }    
}
