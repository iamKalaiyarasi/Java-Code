package Test;

public class CountNumOfString {
    public static void main(String[] args) {

        String str = "Kalaiyarasi is a girl";
//        int count = 1;
//        for(int i = 0; i < str.length(); i++){
//            if(str.charAt(i) == ' ') {
//                count++;
//            }
//        }
//        System.out.println(count);

//        Java 8

        int count = str.split(" ").length;
        System.out.println(count);
    }
}
