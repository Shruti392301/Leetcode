import java.util.Scanner;
import java.util.Arrays;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the word 1: ");
        String s1 = sc.nextLine();
        System.out.print("Enter the word 2: ");
        String s2 = sc.nextLine();

        if(s1.length() != s2.length()){
            System.out.print("Not an anagram");
        }else{
            char[] a = s1.toCharArray();
            char[] b = s2.toCharArray();

            Arrays.sort(a);
            Arrays.sort(b);

            if(Arrays.equals(a,b)){
                System.out.print("Anagram");
            }else{
                System.out.print("Not a anagram");
            }
        }
       sc.close();
    }    
}