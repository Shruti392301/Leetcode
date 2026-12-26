public class Longest_common_prefix {
    public String longestCommonPrefix(String[] strs) {
        String ans = "";
        for (int i = 0; i < strs[0].length(); i++) {
            char ch = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != ch) { // checks weather string ended then compare
                    return ans;
                }
            }
            ans = ans + ch;
        }
        return ans;
    }

    public static void main(String args[]) {
        String[] strs = { "flower", "flow", "flight" };
        Longest_common_prefix obj = new Longest_common_prefix();

        System.out.println(obj.longestCommonPrefix(strs));
    }
}
