import java.util.Arrays;
class Floor_and_ceil {
    public static int[] find(int[] nums, int x){
        int low = 0;
        int high = nums.length-1;
        int floor = -1;
        int ceil = -1;

        while(low<= high){
            int mid = low+(high-low)/2;

            if(nums[mid] == x){
                return new int[]{x,x};
            }
            else if(nums[mid] < x){
                floor = nums[mid];
                low=mid+1;
            }
            else{
                ceil = nums[mid];
                high=mid-1;
            }
        }
        return new int[]{floor, ceil};
    }
    public static void main(String[] args) {
        int[] nums = {3, 4, 4, 7, 8, 10};
        int x = 5;
        System.out.println(Arrays.toString(find(nums, x)));    }
}
