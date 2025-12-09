package Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Test1 {



    public static void main(String[] args) {

        List<Integer> val = Arrays.asList(2,5,8,3,9,2,8,3);

        Set<Integer> set = new HashSet<>();

        Set<Integer> set2 = val.stream().filter(s -> set.add(s)).collect(Collectors.toSet());

List<Integer> list = val.stream().distinct().collect(Collectors.toList());

        System.out.println(list);



    }
}
