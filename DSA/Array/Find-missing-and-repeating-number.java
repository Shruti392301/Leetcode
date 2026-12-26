
class FindMissingAndRepeatingNumber {

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 6, 1 };
        int n = arr.length;

        // int[] ans = find(arr, n);
        int[] ans = optimal(arr, n);
        System.out.println("Repeating number: " + ans[0]);
        System.out.println("Missing number: " + ans[1]);
    }

    public static int[] find(int[] arr, int n) {

        // Create frequency array
        int[] hash = new int[n + 1];

        // Step 1: Count frequency
        for (int i = 0; i < n; i++) {
            hash[arr[i]]++;
        }

        int repeating = -1;
        int missing = -1;

        // Step 2: Find repeating and missing
        for (int i = 1; i <= n; i++) {

            if (hash[i] == 2) {
                repeating = i;
            }

            else if (hash[i] == 0) {
                missing = i;
            }
        }

        // Return both numbers
        return new int[] { repeating, missing };
    }

    public static int[] optimal(int[] arr, int n){
        long SN = (long)n * (n+1)/ 2;
        long S2N = (long)n*(n+1)*(2*n+1)/6;
        long s = (long) 0;
        long s2 = (long) 0;
        for(int i=0; i<n; i++){
            s +=arr[i];
            s2 += arr[i] * arr[i];
        }
        long val1 = s - SN;       // x - y
        long val2 = s2 - S2N;     // x² - y²
        val2 = val2/val1; //x+y
        long x = (long) (val1 + val2)/2;
        long y = (long) x-val1;
        return new int[] {(int)x, (int)y} ;
    }
}
