import java.util.Scanner;

class lcm{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two number: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int lcm=0;
        int max;
        if(a>b){
            max = a;
        }else{
            max = b;
        }
        for(int i=max; ; i++){
            if(i%a==0 && i%b == 0){
                lcm = i; break;
            }
        }
        System.out.print(lcm);
        sc.close();
    }    
}