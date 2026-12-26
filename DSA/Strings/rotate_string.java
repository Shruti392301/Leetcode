public class rotate_string {
    public static void main(String args[]){
        String s = "abcde";
        String goal = "cdeab";
        boolean isRotated = false;
        if(s.length()!=goal.length()){
            isRotated  = false;
        }
        else{
            for(int i=0;i<s.length();i++){
                s=s.substring(1)+s.charAt(0);
                if(s.equals(goal)){
                    isRotated = true;
                    break;
                }
            }
        }
        System.out.print(isRotated);
    }
}
