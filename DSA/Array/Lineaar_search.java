public class Lineaar_search {

    public static void main(String[] args) {
        int[] arr = { 23, 76, 23, 68, 56 };
        int target = 56;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.print("Element found at index " + i);
                found = true;
                break;
            }
        }
        if (found == false) {
            System.out.println("Element not found");
        }

    }
}
