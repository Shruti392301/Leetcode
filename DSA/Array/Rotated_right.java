public class Rotated_right {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50 };

        System.out.println("Array before rotate: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" " + arr[i]);
        }
        System.out.println();

        int last = arr[arr.length-1];
        for (int i = arr.length-1; i>0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = last;

        System.out.println("Array After rotate: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" " + arr[i]);
        }
    }
}
