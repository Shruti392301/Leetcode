import java.util.Scanner;
class sorted_array{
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
        boolean condition = true;
        for(int i=0; i<n-1; i++){
            if(arr[i]>arr[i+1]){
                condition = false;
            }
        }
        if(condition){
            System.out.print("Sorted Array");
        }else{
            System.out.print("Unsorted Array");
        }
        sc.close();
    }
}
