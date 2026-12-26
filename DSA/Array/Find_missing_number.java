import java.util.Scanner;
class Find_missing_number{
    public static void main(String[] args){
        int n;
        System.out.print("Enter the number of elements: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements in array: ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int expectedsum = (n + 1) * (n + 2) / 2;
        int actualsum = 0;
        for(int i=0; i<n; i++){
            actualsum = actualsum+arr[i];
        }
        int missing = expectedsum - actualsum;
        System.out.print("Missing Number: "+ missing);
        sc.close();
    }
}
