class Solution {
    public boolean isIsomorphic(String s, String t) {
        //map character s->t
       HashMap<Character, Character> map1 = new HashMap<>();
        //map character t->s
       HashMap<Character, Character> map2 = new HashMap<>();

        for(int i=0; i<s.length();i++){
            //get characters at current index
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            //check mapping from s to t
            if(map1.containsKey(ch1)){
                //if ch1 is already mapped to diff character
                //then strings are not isomorphic
                if(map1.get(ch1) != ch2){
                    return false;
                }
            }else{
                //if  ch1 is not present, create a new mapping
                map1.put(ch1, ch2);
            }

            //cehck reverse mapping from t->s
            if(map2.containsKey(ch2)){

                //if ch2 is already mapped to diff character
                //then strings are not isomorphic
                if(map2.get(ch2) != ch1){
                    return false;
                }
            }else{
                //if ch2 is not present create a reverse mapping
                map2.put(ch2,ch1);
            }
        }
        return true;
    }
}