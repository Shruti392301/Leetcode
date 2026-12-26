
class Find_missing_number_positive {
    public static void main(String[] args) {

        int[] arr = {-2, -1, 0, 1, 3, 4};
        int num = 1;
        boolean found = false;

        while (true) {

            found = false;

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == num) {
                    found = true;
                    break;
                }
            }

            if (found == false) {
                System.out.println("Smallest missing positive number: " + num);
                break;
            }

            num++;
        }
    }
}
