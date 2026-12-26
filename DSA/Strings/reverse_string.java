public class reverse_string {
    public static void main(String args[]) {
        StringBuilder s = new StringBuilder("aman");
        for (int i = 0; i < s.length() / 2; i++) {
            int front = i;
            int back = s.length() - i - 1;
            char frontChar = s.charAt(front);
            char backChar = s.charAt(back);
            s.setCharAt(front, backChar);
            s.setCharAt(back, frontChar);
        }
        System.out.println(s);
    }
}
