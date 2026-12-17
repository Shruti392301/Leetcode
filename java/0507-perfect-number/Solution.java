class Solution {
    public boolean checkPerfectNumber(int num) {
        int n = num;
        int sum = 0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                sum = sum+i;
            }
        }
        boolean perfect;
        if(sum == n){
            perfect=true;
        }else{
            perfect=false;
        }
        return perfect;
    }
}