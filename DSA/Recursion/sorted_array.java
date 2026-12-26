package Recursion;

public class sorted_array {
    public static void sorted(int[] arr, int i){
        if(i == arr.length-1){
            System.out.println("Array is sorted");
            return;
        }
        if(arr[i]>arr[i+1]){
            System.out.println("Array is not sorted");
            return;
        }
        sorted(arr, i+1);
    }
    public static void main(String args[]){
        int[] arr = {10,3,5,6,7,9};
        sorted(arr, 0);
    }
}
