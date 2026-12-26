
import java.util.*;

public class SortFrequency {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Store unique characters
        ArrayList<Character> list = new ArrayList<>(map.keySet());

        // Sort by frequency and alphabetically
        Collections.sort(list, (a, b) -> {

            if (!map.get(a).equals(map.get(b))) {
                return map.get(b) - map.get(a);
            }

            return a - b;
        });

        System.out.println(list);

        sc.close();
    }
}
