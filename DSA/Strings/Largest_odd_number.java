import java.util.Scanner;

class Largest_odd_number {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String num = sc.nextLine();
        int index = -1;
        for (int i = num.length() - 1; i >= 0; i--) {
            int digit = num.charAt(i) - '0';
            if (digit % 2 != 0) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("");
        }
        int start = 0;
        while (start <= index && num.charAt(start) == '0') {
            start++;
        }
        System.out.println(num.substring(start, index + 1));
        sc.close();
    }
}
