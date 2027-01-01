class Total_times_array_rotated{
    public static int find(int[] arr){
        int low = 0;
        int high = arr.length - 1;
        int ans = Integer.MAX_VALUE;
        int index = -1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[low] <= arr[high]){
                if(arr[low] < ans){
                    index = low;
                    ans = arr[low];
                }
                break;
            }
            
            if(arr[low] <= arr[mid]){
                if(arr[low]<ans){
                    index = low;
                    ans = arr[low];
                }
                low = mid+1;
            }
            else{
                high = mid-1;
                if(arr[mid]<ans){
                    ans = arr[mid];
                }
            }
        }
        return index;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2, 3};
        int result = find(arr);
        System.out.println("The total times the array is rotated is: " + result);
    }
}