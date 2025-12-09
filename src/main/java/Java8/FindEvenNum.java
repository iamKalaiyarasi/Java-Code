package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindEvenNum {

    public static void main(String[] args) {

        List<Integer> evenList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//        List<Integer> even = evenList.stream().filter(e -> e % 2 == 0).collect(Collectors.toList());
//
//        System.out.println(even);


        for(int i =0; i < evenList.size(); i++){
            if(evenList.get(i)%2==0){
                    System.out.println(evenList.get(i));
            }
        }
    }
}
