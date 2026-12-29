import java.util.HashMap;

class Count_subarrays_with_given_k {
    public static int find(int[] arr, int k){
        int xr = 0;
        int cnt = 0;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        mpp.put(0,1);
        for(int i=0; i< arr.length; i++){
            xr = xr^arr[i];
            int x = xr ^ k; 
            cnt += mpp.getOrDefault(x,0);
            mpp.put(xr, mpp.getOrDefault(xr, 0)+1);
        } 
        return cnt;
}
    public static void main(String[] args){
        int[] arr = {4,2,2,6,4};
        int k = 0;
        int result = find(arr, k);
        System.out.println(result);
    }
}
