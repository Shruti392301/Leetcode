
import java.util.Scanner;

class SumAverage {
    public static void main(String[] args) {

        int n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter the elements in array: ");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
        }

        double avg = (double) sum / n;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);

        sc.close();
    }
}
