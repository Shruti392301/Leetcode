
class Solution {

    public static int mergeSort(int[] arr, int left, int right) {

        int cnt = 0;

        // Base case
        if (left >= right) {
            return cnt;
        }

        int mid = left + (right - left) / 2;

        // Divide the array into two halves
        cnt += mergeSort(arr, left, mid);
        cnt += mergeSort(arr, mid + 1, right);

        // Count reverse pairs before merging
        cnt += countPairs(arr, left, mid, right);

        // Merge both sorted halves
        merge(arr, left, mid, right);

        return cnt;
    }

    public static int countPairs(int[] arr, int low, int mid, int high) {

        int right = mid + 1;
        int cnt = 0;

        // Both halves are already sorted
        for (int i = low; i <= mid; i++) {

            // Check reverse pair condition
            while (right <= high && arr[i] > 2L * arr[right]) {
                right++;
            }

            // Count valid pairs
            cnt += (right - (mid + 1));
        }

        return cnt;
    }

    public static void merge(int[] arr, int left, int mid, int right) {

        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        // Compare and insert smaller elements
        while (i <= mid && j <= right) {

            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // Copy remaining left elements
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy remaining right elements
        while (j <= right) {
            temp[k++] = arr[j++];
        }

        // Copy sorted elements back
        for (int x = 0; x < temp.length; x++) {
            arr[left + x] = temp[x];
        }
    }

    // LeetCode requires this exact method name
    public int reversePairs(int[] nums) {

        return mergeSort(nums, 0, nums.length - 1);
    }
}
