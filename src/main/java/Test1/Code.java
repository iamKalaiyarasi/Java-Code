package Test1;

import java.util.*;
import java.util.stream.Collectors;

public class Code {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 9, 1,8, 4, 5, 6, 7,1, 8, 9, 10);

        Set<Integer> set = new HashSet<>();

        Set<Integer> result = list.stream().filter(n -> !set.add(n)).collect(Collectors.toSet());

        System.out.println(result);





    }




}
