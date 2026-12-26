import java.util.Scanner;
class Move_zero_to_end{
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
        int j= 0;
        for (int i=0;i<n;i++){
            if(arr[i]!=0){
                arr[j] = arr[i];
                j++;
            }
        }
        while(j<n){
            arr[j] = 0;
            j++;
        }
        
        System.out.println("Array after moving zeros:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
                sc.close();

    }
}
