import java.util.HashMap;
import java.util.PriorityQueue;
class Count {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a,b) -> map.get(b) - map.get(a)
        );

        pq.addAll(map.keySet());

        StringBuilder ans = new StringBuilder();

        while(!pq.isEmpty()){
            char ch = pq.poll();
            int freq = map.get(ch);

            for(int i=0;i<freq;i++){
                ans.append(ch);
            }
        }
        return ans.toString();
    }
    public static void main(String args[]){
    String s = "tree";

    Count obj = new Count();

    String ans = obj.frequencySort(s);

    System.out.println(ans);
    }
}