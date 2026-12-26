package Recursion;

public class array_sum {
    public static int calculate(int[] arr, int i){ 
        if(i==arr.length){
            return 0;
        }
        return arr[i]+calculate(arr, i+1);
    }

    public static void main(String args[]){
        int[] arr = {2,4,2,5,1};
        int result = calculate(arr, 0);
        System.out.print(result);
    }
}
