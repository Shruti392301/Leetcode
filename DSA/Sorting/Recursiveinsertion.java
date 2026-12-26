
package Sorting;

public class Recursiveinsertion {

    public static void printArray(int arr[]) {
        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void RecursiveSort(int arr[], int n, int i) {

        if(i == n) {
            return;
        }

        int current = arr[i];
        int j = i - 1;
        while(j >= 0 && current < arr[j]) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = current;

        RecursiveSort(arr, n, i + 1);
    }

    public static void main(String[] args) {

        int[] arr = {23, 54, 99, 34, 97};

        RecursiveSort(arr, arr.length, 1);

        printArray(arr);
    }
}
