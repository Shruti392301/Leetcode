public class Palindrome_check {
    public static void main(String args[]){
        StringBuilder sb = new StringBuilder("heh");
        String original = sb.toString();
        for(int i=0; i<sb.length()/2; i++){
            int front = i;
            int back = sb.length()-i-1;
            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);
            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);
        }
        if(sb.toString().equals(original)){
            System.out.println("String is a Palindrome");
        }else{
            System.out.println("String is not a Palindrome");
        }
    }
}
