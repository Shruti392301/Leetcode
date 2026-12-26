import java.util.Scanner;
class remove_duplicate{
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
        for(int i=0; i<n; i++){
            boolean duplicate = false;
            for(int j=i+1;j<n;j++){
                if(arr[i] == arr[j]){
                    duplicate = true;
                    break;
                }
            }
            if(duplicate){
                System.out.print(arr[i]+" ");
            }
        }
       sc.close(); 
    }
}
