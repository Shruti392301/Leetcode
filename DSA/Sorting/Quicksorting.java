package Sorting;

public class Quicksorting {
    public static void printArray(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }

    public static int partition(int arr[], int low, int high){
        int pivot = arr[high];
        int i= low-1;
        for(int j=low; j<high; j++){
            if(arr[j]<pivot){
                i++;
                //swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        int temp=arr[i];
        arr[i] = pivot;
        arr[high] = temp;
        return i; //pivot index
    }

    public static void Sort(int arr[], int low, int high){
        if(low<high){
            int pivot_idx = partition(arr, low, high);
            Sort(arr, low, pivot_idx-1);
            Sort(arr, pivot_idx+1, high);
        }
    }
    public static void main(String[] args) {
        int[] arr = {23,54,99,34,97};
        Sort(arr,0,arr.length-1);
        printArray(arr);
    }
}

//Time Complexity
// worst=O(n^2)
// average=O(nlogn)