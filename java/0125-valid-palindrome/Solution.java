class Solution {
    public boolean isPalindrome(String s) {
        
        String str = s.toLowerCase();
        str = str.replaceAll("[^a-z0-9]","");

        String original = str;

        StringBuilder sb = new StringBuilder(str);
        sb.reverse();
        if(original.equals(sb.toString())){
            return true;
        }else{
            return false;
        }
    }
}