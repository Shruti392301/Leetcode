import java.util.ArrayList;
class Union_of_two_array {
    public static void main(String args[]){
        int[] arr1 = {1,2,3,4,5,7,8};
        int[] arr2 = {1,2,7};
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0;i<arr1.length;i++){
            if(!result.contains(arr1[i])){
                result.add(arr1[i]);
            }
        }
        for(int i=0;i<arr1.length;i++){
            if(!result.contains(arr1[i])){
                result.add(arr2[i]);
            }
        }
        System.out.println(result);
    }
}
