public class Print_subarray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};

        // First loop: Starting index
        for (int i = 0; i < arr.length; i++) {

            // Second loop: Ending index
            for (int j = i; j < arr.length; j++) {

                // Third loop: Print elements
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }

                System.out.println();
            }
        }
    }
}