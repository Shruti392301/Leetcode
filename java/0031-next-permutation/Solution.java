class Solution {
    public void nextPermutation(int[] nums) {
        int ind = -1;
        int n = nums.length;
        for(int i=n-2; i>=0; i--){
            if(nums[i] < nums[i+1]){
                ind = i;
                break;
            }
        }
        if(ind == -1){
            reverse(nums, 0, n-1);
            return;
        }

        for(int i=n-1; i>ind; i--){
            if (nums[i] > nums[ind]) {
                int temp = nums[i];
                nums[i] = nums[ind];
                nums[ind] = temp;

                break;
            }
        }
        reverse(nums, ind+1, n-1);
        
    }
    public void reverse(int[] nums, int start, int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }
}

// 1. Find the breaking point
   
//    Find the first index from the right where nums[i] < nums[i+1].
// 2. Find the next greater element
   
//    Find an element from the right that is greater than the breaking-point element.
// 3. Swap
   
//    Exchange those two elements.
// 4. Reverse the remaining part
   
//    Reverse all elements after the breaking point.