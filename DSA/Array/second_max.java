import java.util.Scanner;
class second_max{
    public static void main(String[] args){
        int n;
        System.out.print("Enter the number of elements: ");
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements in array");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        
        int max = arr[0];
        int secondlargest = 0;
        for(int i=1; i<n; i++){
            if(arr[i]>max){
                secondlargest = max;
                max = arr[i];
            }else if(arr[i] < max && arr[i] > secondlargest){
                secondlargest = arr[i];
            }
        }
        System.out.print(secondlargest);
        sc.close();
    }
}
