class Solution {
    public void reverseString(char[] s) {
        char[] str = s;
        for (int i = 0; i < str.length / 2; i++) {
            int front = i;
            int back = str.length - i - 1;
            char frontChar = str[front];
            char backChar = str[back];
            s[front] = backChar;
            s[back] = frontChar;
        }
        System.out.println(str);
    }
}