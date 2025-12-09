package Test;

public class swapwithoutthirdVariable {

    public static void main(String[] args) {

        int x = 10;
        int y = 20;
//        int temp = 0;
        x = x + y;
        y = x - y;
        x = x - y;

//        temp = x;
//        x = y;
//        y = temp;


        System.out.println(x);
        System.out.println(y);
    }
}
