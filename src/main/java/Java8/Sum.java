package Java8;

import java.util.Arrays;
import java.util.List;


public class Sum {

    public static void main(String args[]){
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

//        int sum = list.stream().mapToInt(a -> a).sum();
//        System.out.println(sum);
//
//        int sum1 = list.stream().mapToInt(Integer::intValue).sum();

//        System.out.println(sum1);

        int sum =0;
        for(int i = 0; i < list.size(); i++){
            sum = i + sum;
            sum++;
        }
        System.out.println(sum);



    }
}
