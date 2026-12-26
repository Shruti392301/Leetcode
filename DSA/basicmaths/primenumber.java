import java.util.Arrays;

class primenumber {
    public static int countPrimes(int n) {
        if(n<=2){
            return 0;
        }
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        isPrime[1] = true;

        for(int i=2; i*i<n; i++){
            if(isPrime[i]){
                for(int j=i*i; j<n; j+=i){
                    isPrime[j] = false;
                }
            }
        }
        int count = 0;
        for(int i=2;i<n;i++){
            if(isPrime[i]){
                count++;
            }
        }
        return count;
            
        }
        public static void main(String args[]){
            int n = 7;
            int count = countPrimes(n);
            System.out.println(count);
        }

    }
