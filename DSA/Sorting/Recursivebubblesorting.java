package Sorting;

public class Recursivebubblesorting {
    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void BubbleSort(int arr[], int n, int i) {
        if(n==1){
            return;
        }
        if(i==n-1){
            BubbleSort(arr,n-1,0);
            return;
        }
        if(arr[i]>arr[i+1]){
            int temp = arr[i];
            arr[i] = arr[i+1];
            arr[i+1]=temp;
        }

        BubbleSort(arr, n, i+1);
    }

    public static void main(String[] args) {
        int[] arr = { 23, 54, 99, 34, 97 };
        BubbleSort(arr, arr.length, 0);
        printArray(arr);
    }
}