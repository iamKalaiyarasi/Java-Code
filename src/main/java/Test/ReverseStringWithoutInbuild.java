package Test;

import java.util.Arrays;

public class ReverseStringWithoutInbuild {

    public static void main(String args[]) {

        String str = "Kalaiyarasi";

//        String rev = "";
//
//       for(int i = str.length() - 1; i >=0; i--){
//           rev = rev + str.charAt(i);
//       }
//       System.out.println(rev);

//        Java 8

        String rev = Arrays.stream(str.split("")).reduce("", (a,b) -> b +a);
        System.out.println(rev);
    }
}
