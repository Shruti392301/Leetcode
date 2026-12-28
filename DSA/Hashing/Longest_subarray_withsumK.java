class Longest_subarray_withsumK{
    public static int find(int[] arr, int k){
        int left = 0, right=0;
        int maxLen = 0;
        int sum = arr[0];
        int n = arr.length;
        while(right<n){
            while(left <= right && sum > k){
                sum -= arr[left];
                left++;
            }
            if(sum == k){
                maxLen = Math.max(maxLen, right-left+1);
            }
            right++;
            if(right < n) sum += arr[right];
        }
        return maxLen;
    }

    public static void main(String[] args){
        int[] arr = {2, 10, 4};
        int k = 0;
        int max = find(arr,k);
        System.out.print(max);
    }
}