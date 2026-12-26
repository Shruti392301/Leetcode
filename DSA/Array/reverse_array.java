import java.util.Scanner;
class reverse_array{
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
        System.out.print("Original Array: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }       
        int start = 0;
        int end = n-1;
        int temp;
        while(start<end){
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--; 
        }
        System.out.print("Reversed Array: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }sc.close();
    }
}

// arr[start] = arr[start] ^ arr[end];
// arr[end] = arr[start] ^ arr[end];
// arr[start] = arr[start] ^ arr[end]; 
