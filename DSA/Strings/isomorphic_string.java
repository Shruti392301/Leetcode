
import java.util.HashMap;

class isomorphic_string {
    public boolean isIsomorphic(String s, String t) {

        // Map characters s -> t
        HashMap<Character, Character> map1 = new HashMap<>();

        // Map characters t -> s
        HashMap<Character, Character> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {

            // Get characters at current index
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            // Check mapping from s to t
            if (map1.containsKey(ch1)) {

                if (map1.get(ch1) != ch2) {
                    return false;
                }

            } else {
                map1.put(ch1, ch2);
            }

            // Check reverse mapping from t -> s
            if (map2.containsKey(ch2)) {

                if (map2.get(ch2) != ch1) {
                    return false;
                }

            } else {
                map2.put(ch2, ch1);
            }
        }

        return true;
    }
    public static void main(String[] args) {
        String s = "egg";
        String t = "tree";
        isomorphic_string obj = new isomorphic_string();
        
        System.out.println(obj.isIsomorphic(s,t));

    }
}
