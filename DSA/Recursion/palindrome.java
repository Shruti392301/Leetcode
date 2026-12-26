package Recursion;

public class palindrome {
    public static StringBuilder reverse(StringBuilder s, int i){
        if(i >= s.length()/2){
            return s;
        }
        
        int front = i;
        int back = s.length() -i-1;
        char frontChar = s.charAt(front);
        char backChar = s.charAt(back);
        s.setCharAt(front, backChar);
        s.setCharAt(back, frontChar);
        return reverse(s, i+1);
    }
    public static void main(String args[]){
        StringBuilder s = new StringBuilder("hello");
        String original = s.toString();
        s = reverse(s,0);
        System.out.println(s);
        if(original.equals(s.toString())){
            System.out.print("String is a palindrome");
        }else{
            System.out.println("Not a Palindrome");
        }
    }
}
