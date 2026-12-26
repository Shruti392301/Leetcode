import java.util.*;

class basics {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String name = "Shruti";
        String lastname = "gaikwad";

        String fullname = name + lastname;

        for (int i = 0; i < fullname.length(); i++) {
            // System.outintln(fullname.charAt(i));
        }
        String name1 = "shruti";
        String name2 = "shruti";
        if (name1.compareTo(name2) == 0) {
            //System.out.print("Strings are equal");
        } else {
            //System.out.print("Strings are not equal");
        }

        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);
        System.out.println(sb.charAt(0));
        sb.setCharAt(0, 'P');
        System.out.println(sb);

        sb.insert(0,'R');
        System.out.println(sb);

        sb.delete(0,2);
        System.out.println(sb);
        sc.close();

        //st.append for adding the string at the end of the stringbuilder
        
    }
}
