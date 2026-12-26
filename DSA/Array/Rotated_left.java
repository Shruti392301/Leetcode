public class Rotated_left {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50 };
        int first = arr[0];
        System.out.println("Array before rotate: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" " + arr[i]);
        }
        System.out.println();
        for (int i = 0; i < arr.length-1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
        System.out.println("Array after rotate: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" " + arr[i]);
        }
    }
}
