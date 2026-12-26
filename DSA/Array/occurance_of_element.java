import java.util.Scanner;
class occurance_of_element{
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
        boolean[] visited = new boolean[n];
        for(int i=0;i<n;i++){
            if(visited[i]){
                continue;
            }
            int count = 1;
            for(int j=i+1; j<n;j++){
                if(arr[i]==arr[j]){
                    count++;
                    visited[j] = true;
                }
            }
            System.out.print(arr[i]+" occurs " + count + " times ");
        }        sc.close();

    }
}
