
class  Highest_occuring_element {
    public static void main(String[] args) {
        int[] arr = {1,2,4,4,6,2, 4};
        int maxFreq = 0;
        int answer =0;
        for(int i=0;i<arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]== arr[j]){
                    count++;
                }
            }
            if(maxFreq<count){
                maxFreq=count;
                answer=arr[i];
            }
        }
        System.out.print("Max number: "+answer+" with Frequency "+maxFreq);
    }
} 
    

