import java.util.Scanner;

class armstrong{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        int original = n;
        int temp = n;
        int power = 0;
        int armstrong = 0;
        
        while(temp!=0){
            temp = temp/10;
            power++;
        }
        
        temp = n;
        while(temp!=0){
            int base = temp%10;
            armstrong += (int) Math.pow(base,power);
            temp = temp/10;
        }
        
         if (armstrong == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }sc.close();
    }    
}