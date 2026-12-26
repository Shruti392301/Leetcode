public class sum_of_max_min {
  public static void main(String args[]){
    int[] arr = {3,4,6,2,5,2,2,4};

    int maxFreq = 0;
    int minFreq = arr.length;
    for(int i=0;i<arr.length;i++){
      int count = 0;
      for(int j=0;j<arr.length;j++){
          if(arr[i]==arr[j]){
            count++;
          }
      }
      if(maxFreq<count){
        maxFreq=count;
      }
      if(minFreq>count){
        minFreq=count;
      }
    }
    int answer = maxFreq+minFreq;
    System.out.println(answer);
  }
}