import java.util.ArrayList;

class Leader_in_a_array {
    public static void main(String args[]){
        int[] arr = {-3, 4, 5, 1, -30, -10};
        int max = Integer.MIN_VALUE;
        ArrayList<Integer> leaders = new ArrayList<>();
        for(int i=arr.length-1;i>=0;i--){
            if(max<arr[i]){
                leaders.add(arr[i]);
                max=arr[i];
            }
        }
        System.out.println(leaders);        
    }
}