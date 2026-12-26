package Recursion;

public class reverse_array {
    public static void reverse(int[] arr, int start, int end){
        if(start>end){
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+ " ");
            }
            return;
        }
        int temp;
        temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        reverse(arr, start+1, end-1);
    }
    public static void main(String args[]){
        int[] arr = {2,6,8,3,9,0};
        int start = 0;
        int end = arr.length - 1;
        reverse(arr, start, end);
    }
}
