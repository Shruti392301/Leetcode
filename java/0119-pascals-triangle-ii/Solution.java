class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans = new ArrayList<>();
        long num = 1;
        for(int j=0; j<=rowIndex; j++){
                ans.add((int) num);
                num = num*(rowIndex-j)/(j+1);
            }
     return ans;
    }
}